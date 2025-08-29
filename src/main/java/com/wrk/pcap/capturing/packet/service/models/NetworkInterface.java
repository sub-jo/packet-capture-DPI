package com.wrk.pcap.capturing.packet.service.models;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class NetworkInterface extends BaseEntity{
    @NotBlank
    @NotNull
    String nif;
    String flag;
    String ipv4;
    String ipv6;
    String inet;
    String netMask;
    String broadcast;
}
