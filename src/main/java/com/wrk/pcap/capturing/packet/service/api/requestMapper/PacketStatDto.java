package com.wrk.pcap.capturing.packet.service.api.requestMapper;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

@Validated
@Getter
@Setter
@NoArgsConstructor
public class PacketStatDto {
    @JsonProperty("packetRcv")
    @Min(1)
    private Long packetRcv;
    @JsonProperty("packetDrop")
    @Min(1)
    private Long packetDrop;
}
