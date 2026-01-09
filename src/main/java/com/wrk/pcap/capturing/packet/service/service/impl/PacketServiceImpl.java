package com.wrk.pcap.capturing.packet.service.service.impl;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.mapper.PacketRequestMapper;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import com.wrk.pcap.capturing.packet.service.repository.PacketStatRepository;
import com.wrk.pcap.capturing.packet.service.utils.PatchUtil;
import com.wrk.pcap.shared.core.data.FindAllAttributesObject;
import com.wrk.pcap.shared.core.exception.ErrorCode;
import com.wrk.pcap.shared.core.exception.ExceptionRegistry;
import com.wrk.pcap.shared.core.util.OffsetLimitPageable;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.util.CollectionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import com.wrk.pcap.capturing.packet.service.repository.PacketRepository;
import com.wrk.pcap.capturing.packet.service.service.PacketService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Slf4j
@Service
@RequiredArgsConstructor
public class PacketServiceImpl implements PacketService {
    private final PacketRepository packetRepository;
    private final PacketRequestMapper packetRequestMapper;
    private final PacketStatRepository packetStatRepository;
    private final ExceptionRegistry exceptionRegistry;
    @Override
    public Packet createPacket(PacketRequestDto packetRequest) throws IllegalArgumentException{
        log.info("Creating a new packet from request: {}", packetRequest);
        if(packetRequest.getPacketStatId()==null || !packetStatRepository.existsById(packetRequest.getPacketStatId())){
            throw exceptionRegistry.create(ErrorCode.NOT_FOUND,"Packet statistics must not be null or empty");
        }
        Packet packet = packetRequestMapper.toEntity(packetRequest);
        return packetRepository.save(packet);
    }

    @Override
    public Packet patchPacket(PacketRequestDto packetRequest, Long id) {

        Packet packet = packetRepository.findById(id).orElseThrow(() ->  new IllegalArgumentException("Packet with current Id not exist"));
        Packet p = packetRequestMapper.toEntity(packetRequest);
        PatchUtil.mergePatch(packetRequest,packet);
        return packetRepository.save(packet);
    }

    @Override
    public Page<Packet> listPackets(Predicate predicate, FindAllAttributesObject validatedParams) {
        log.trace("BEGIN:ListPackets:  offset: {}, limit: {}", validatedParams.getOffset(), validatedParams.getLimit());
        return packetRepository.findAll(predicate, OffsetLimitPageable.of(validatedParams.getOffset(),
                validatedParams.getPage(), validatedParams.getLimit(), Sort.by(Packet.class.getName())));
    }
}
