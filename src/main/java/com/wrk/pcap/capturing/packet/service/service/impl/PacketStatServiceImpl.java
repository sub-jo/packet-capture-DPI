package com.wrk.pcap.capturing.packet.service.service.impl;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketStatDto;
import com.wrk.pcap.capturing.packet.service.mapper.PacketStatRequestMapper;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import com.wrk.pcap.capturing.packet.service.repository.PacketStatRepository;
import com.wrk.pcap.capturing.packet.service.service.PacketStatService;
import com.wrk.pcap.capturing.packet.service.utils.PatchUtil;
import com.wrk.pcap.shared.core.data.FindAllAttributesObject;
import com.wrk.pcap.shared.core.util.OffsetLimitPageable;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class PacketStatServiceImpl implements PacketStatService {
    private final PacketStatRepository packetStatRepository;
    private final PacketStatRequestMapper packetStatRequestMapper;

    @Override
    public PacketStat createPacketStat(PacketStatDto packetStatDto) throws IllegalArgumentException {
        if(packetStatDto == null){
            throw new IllegalArgumentException("PacketStat must not be null or empty");
        }
        PacketStat packetStat = packetStatRequestMapper.toEntity(packetStatDto);
        return packetStatRepository.save(packetStat);
    }

    @Override
    public PacketStat patchPacketStat(PacketStatDto packetStatDto, Long id) {
        log.trace("Begin: Patch PacketStat");
        PacketStat packetStat = packetStatRepository.findById(id)
                        .orElseThrow(()-> new IllegalArgumentException("PacketStat not found with id: " + id));
        PacketStat patchPacket = packetStatRequestMapper.toEntity(packetStatDto);

        PatchUtil.mergePatch(patchPacket,packetStat);
        return packetStatRepository.save(packetStat);
    }

    @Override
    public Page<PacketStat> listPacketStats(Predicate predicate, FindAllAttributesObject validatedParams) {
        log.trace("BEGIN:listPacketStats:  offset: {}, limit: {}",  validatedParams.getOffset(), validatedParams.getLimit());
        return packetStatRepository.findAll(predicate, OffsetLimitPageable.of(validatedParams.getOffset(),
                validatedParams.getPage(), validatedParams.getLimit(), Sort.by(PacketStat.class.getName())));

    }
}
