package com.wrk.pcap.capturing.packet.service.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
public class Packet extends BaseEntity {
    @NotNull
    String dataLink;
    String srcMacAddress;
    String dstMacAddress;
    String etherType;
    String srcIpv4;
    String dstIpv4;
    String protocol;
    String srcIpv6;
    String dstIpv6;
    Byte ttl;
    String srcPort;
    String dstPort;
    Instant timestamp;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "packet_stat_id")
    private PacketStat packetStat;
}
