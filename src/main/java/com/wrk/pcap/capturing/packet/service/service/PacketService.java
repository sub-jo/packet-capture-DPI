package com.wrk.pcap.capturing.packet.service.service;

import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import com.querydsl.core.types.Predicate;
import com.wrk.pcap.shared.core.data.FindAllAttributesObject;
import org.springframework.data.domain.Page;

public interface PacketService {
    Packet createPacket(PacketRequestDto packetRequest) throws  IllegalArgumentException;
    Packet patchPacket(PacketRequestDto packetRequest, Long id);
    Page<Packet> listPackets(Predicate predicate, FindAllAttributesObject findAllAttributesObject);

}
