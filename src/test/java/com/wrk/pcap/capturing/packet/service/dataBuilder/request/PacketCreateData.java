package com.wrk.pcap.capturing.packet.service.dataBuilder.request;

import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import lombok.Builder;


public class PacketCreateData {

    private static final String DATALINK = "Ethernet";
    private static final String SRC_MAC_ADDRESS = "00:00:00:00:00:01";
    private static final String DST_MAC_ADDRESS = "00:00:00:00:00:02";
    private static final String ETHER_TYPE = "0800";
    private static final String SRC_IPV4 = "192.168.0.1";
    private static final String DST_IPV4 = "192.168.0.2";
    private static final String PROTOCOL = "TCP";
    private static final String SRC_IPV6 = "::1";
    private static final String DST_IPV6 = "::2";
    private static final Byte TTL = 64;
    private static final String SRC_PORT = "12345";
    private static final String DST_PORT = "80";
    private static final Long PACKET_STAT_ID = 1L;


    private PacketCreateData() {
    }

    @Builder(buildMethodName = "validBuilder")
    private static PacketRequestDto buildValidWithDefaults(
            String dataLink,
            String srcMacAddress,
            String dstMacAddress,
            String etherType,
            String srcIpv4,
            String dstIpv4,
            String protocol,
            String srcIpv6,
            String dstIpv6,
            Byte ttl,
            String srcPort,
            String dstPort,
            Long packetStatId
    ) {
        PacketRequestDto dto = new PacketRequestDto();
        dto.setDataLink(dataLink != null ? dataLink : DATALINK);
        dto.setSrcMacAddress(srcMacAddress != null ? srcMacAddress : SRC_MAC_ADDRESS);
        dto.setDstMacAddress(dstMacAddress != null ? dstMacAddress : DST_MAC_ADDRESS);
        dto.setEtherType(etherType != null ? etherType : ETHER_TYPE);
        dto.setSrcIpv4(srcIpv4 != null ? srcIpv4 : SRC_IPV4);
        dto.setDstIpv4(dstIpv4 != null ? dstIpv4 : DST_IPV4);
        dto.setProtocol(protocol != null ? protocol : PROTOCOL);
        dto.setSrcIpv6(srcIpv6 != null ? srcIpv6 : SRC_IPV6);
        dto.setDstIpv6(dstIpv6 != null ? dstIpv6 : DST_IPV6);
        dto.setTtl(ttl != null ? ttl : TTL);
        dto.setSrcPort(srcPort != null ? srcPort : SRC_PORT);
        dto.setDstPort(dstPort != null ? dstPort : DST_PORT);
        dto.setPacketStatId(packetStatId != null ? packetStatId : PACKET_STAT_ID);
        return dto;
    }



}
