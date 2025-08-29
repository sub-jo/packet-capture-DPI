package com.wrk.pcap.capturing.packet.service.api;

import com.querydsl.core.types.Predicate;
import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketStatDto;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface PacketStatApi {
    String PATH  = "packetStat";
    @RequestMapping(value = "/" + PATH,produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.POST)
    ResponseEntity<PacketStat> createPacketStat(@RequestBody PacketStatDto body) throws IllegalArgumentException;
    @RequestMapping(value = "/" + PATH+ "/{id}",produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.PATCH)
    ResponseEntity<PacketStat> patchPacketStat(@PathVariable Long id, @RequestBody PacketStatDto body) throws IllegalArgumentException;
    @RequestMapping(value = "/" + PATH,produces = {"application/json;charset=utf-8"},consumes = {"application/json;charset=utf-8"},method = RequestMethod.GET)
    ResponseEntity<List<PacketStat>> listPacketStat(Predicate predicate , @RequestParam Integer offset,
                                             @RequestParam Integer limit, @RequestParam String sort) throws IllegalArgumentException;

}
