package com.wrk.pcap.capturing.packet.service.mapper;

import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PacketRequestMapper extends BaseMapper<PacketRequestDto,Packet> {

}
