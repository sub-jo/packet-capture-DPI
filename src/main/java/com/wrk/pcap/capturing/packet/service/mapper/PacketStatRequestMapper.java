package com.wrk.pcap.capturing.packet.service.mapper;

import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketStatDto;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PacketStatRequestMapper extends BaseMapper<PacketStatDto, PacketStat> {

}
