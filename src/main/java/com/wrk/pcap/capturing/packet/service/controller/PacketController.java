package com.wrk.pcap.capturing.packet.service.controller;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.PacketApi;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import com.wrk.pcap.capturing.packet.service.service.PacketService;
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
public class PacketController implements PacketApi {
    private final PacketService packetService;
    private final ValidationUtil validationUtil;
    @Override
    public ResponseEntity<Packet> createPacket(PacketRequestDto body) throws IllegalArgumentException {
        log.trace("create packet request..."+body.getPacketStatId());
        Packet packet = packetService.createPacket(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .eTag("packet:created!!")
                .body(packet);
    }

    @Override
    public ResponseEntity<Packet> patchPacket(Long id, PacketRequestDto body) throws IllegalArgumentException {
        log.trace("patch packet body...");
        Packet packet = packetService.patchPacket(body,id);
        return ResponseEntity.status(HttpStatus.OK).body(packet);
    }

    @Override
    public ResponseEntity<List<Packet>> listPackets(Predicate predicate, Integer offset, Integer limit, String sort) throws IllegalArgumentException {
        log.trace("The List of packets with custom queries");
        FindAllAttributesObject attributesObject = validationUtil.checkFindAllAttributes(offset,limit,sort);
        Page<Packet> page = packetService.listPackets(predicate,attributesObject);
        return ResponseEntity.status(HttpStatus.OK).body(page.getContent());
    }
}
