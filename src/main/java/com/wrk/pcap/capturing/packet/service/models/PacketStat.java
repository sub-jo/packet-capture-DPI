package com.wrk.pcap.capturing.packet.service.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class PacketStat extends BaseEntity{
    Long packetRcv;
    Long packetDrop;
    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true,targetEntity = Packet.class)
    @JoinColumns({
            @JoinColumn(name = "packet_stat_id",foreignKey = @ForeignKey(name = "fk_packet_stat")),
    })
    private List<Packet> packetList= new ArrayList<>();
}
