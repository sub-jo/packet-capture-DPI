package com.wrk.pcap.capturing.packet.service.controller;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.PacketStatApi;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketStatDto;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import com.wrk.pcap.capturing.packet.service.service.PacketStatService;
import com.wrk.pcap.shared.core.component.ValidationUtil;
import com.wrk.pcap.shared.core.data.FindAllAttributesObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequiredArgsConstructor
@Slf4j
public class PacketStatController implements PacketStatApi {
    private final PacketStatService packetStatService;
    private final ValidationUtil validationUtil;

    @Override
    public ResponseEntity<PacketStat> createPacketStat(PacketStatDto body) throws IllegalArgumentException {
        log.trace("create packetStat request...");
        PacketStat packetStat = packetStatService.createPacketStat(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(packetStat);
    }

    @Override
    public ResponseEntity<PacketStat> patchPacketStat(Long id, PacketStatDto body) throws IllegalArgumentException {
        log.trace("patch packetStat request...");
        PacketStat packetStat = packetStatService.patchPacketStat(body,id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(packetStat);
    }

    @Override
    public ResponseEntity<List<PacketStat>> listPacketStat(Predicate predicate, Integer offset, Integer limit, String sort) throws IllegalArgumentException {
        log.trace("listPacketStat request...");
        FindAllAttributesObject attributesObject = validationUtil.checkFindAllAttributes(offset,limit,sort);
        Page<PacketStat> packetStatPage = packetStatService.listPacketStats(predicate,attributesObject);
        return ResponseEntity.status(HttpStatus.OK)
                .body(packetStatPage.getContent());
    }
}
