package com.wrk.pcap.capturing.packet.service.service;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketStatDto;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import com.wrk.pcap.shared.core.data.FindAllAttributesObject;
import org.springframework.data.domain.Page;

public interface PacketStatService {
    PacketStat createPacketStat(PacketStatDto packetStatDto) throws IllegalArgumentException;
    PacketStat patchPacketStat(PacketStatDto packetStatDto, Long id);
    Page<PacketStat> listPacketStats(Predicate predicate, FindAllAttributesObject findAllAttributesObject);
}

