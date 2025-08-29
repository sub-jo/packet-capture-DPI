package com.wrk.pcap.capturing.packet.service.api;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.models.Packet;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface PacketApi {
    String PATH  = "packet";

    @RequestMapping(value = "/" + PATH,produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.POST)
    ResponseEntity<Packet> createPacket(@RequestBody PacketRequestDto body) throws IllegalArgumentException;
    @RequestMapping(value = "/" + PATH+ "/{id}",produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.PATCH)
    ResponseEntity<Packet> patchPacket(@PathVariable Long id, @RequestBody PacketRequestDto body) throws IllegalArgumentException;

    @RequestMapping(value = "/" + PATH,produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.GET)
    ResponseEntity<List<Packet>> listPackets(Predicate predicate ,@RequestParam Integer offset,
                                             @RequestParam Integer limit, @RequestParam String sort) throws IllegalArgumentException;

}
