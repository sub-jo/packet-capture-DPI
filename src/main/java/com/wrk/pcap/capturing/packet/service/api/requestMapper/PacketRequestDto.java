package com.wrk.pcap.capturing.packet.service.api.requestMapper;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@NoArgsConstructor
@Validated
public class PacketRequestDto {
    @JsonProperty("packetId")
    private Long id;
    @JsonProperty("dataLink")
    private String dataLink = null;
    @JsonProperty("srcMacAddress")
    private String srcMacAddress = null;
    @JsonProperty("dstMacAddress")
    private String dstMacAddress = null;
    @JsonProperty("etherType")
    private String etherType = null;
    @JsonProperty("srcIpv4")
    private String srcIpv4 = null;
    @JsonProperty("dstIpv4")
    private String dstIpv4 = null;
    @JsonProperty("srcIpv6")
    private String srcIpv6 = null;
    @JsonProperty("dstIpv6")
    private String dstIpv6 = null;
    @JsonProperty("ttl")
    private Byte ttl = null;
    @JsonProperty("srcPort")
    private String srcPort = null;
    @JsonProperty("dstPort")
    private  String dstPort = null;
    @JsonProperty("protocol")
    private  String protocol = null;
    @JsonProperty("packetStatId")
    private Long packetStatId=null;
}
