package com.wrk.pcap.capturing.packet.service.api;

import com.wrk.pcap.capturing.packet.service.api.requestMapper.PacketRequestDto;
import com.wrk.pcap.capturing.packet.service.dataBuilder.TestDataUtil;
import com.wrk.pcap.capturing.packet.service.dataBuilder.request.PacketCreateData;
import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import com.wrk.pcap.capturing.packet.service.repository.PacketRepository;
import com.wrk.pcap.capturing.packet.service.repository.PacketStatRepository;
import com.wrk.pcap.shared.core.exception.ErrorHandlingController;
import com.wrk.pcap.shared.core.exception.PcapException;
import com.wrk.pcap.shared.core.exception.exceptionBuilder.ExceptionBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.apache.http.HttpStatus;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class PacketApiTest extends AbstractTestBase{
    @Autowired
    MockMvc mockMvc;
    @Autowired
    private PacketRepository repository;
    @Autowired
    private PacketStatRepository packetStatRepository;

    @AfterEach
    void tearDown() throws Exception {
        repository.deleteAll();
        packetStatRepository.deleteAll();
    }
    @Test
    void whenGivenPacketRequest_thenCreatePacketWithCreatedStatus() throws Exception {
        PacketStat packetStat = new PacketStat();
        packetStat.setPacketRcv(1L);
        packetStat.setPacketDrop(2L);
        packetStatRepository.save(packetStat);
        PacketRequestDto packetRequestDto = PacketCreateData.builder().validBuilder();
        String payload = TestDataUtil.prepareRequestBody(packetRequestDto);

        mockMvc.perform(
                post(TestDataUtil.PACKET_PATH)
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(payload)
        )
                .andExpect(matchAll(
                        status().is(HttpStatus.SC_CREATED),
                        status().is2xxSuccessful(),
                        content().string(not(equalTo("error"))),
                        header().exists("Content-Type"),
                        jsonPath("$.dataLink").isNotEmpty(),
                        jsonPath("$.srcMacAddress").value("00:00:00:00:00:01"),
                        jsonPath("$.dstMacAddress").value("00:00:00:00:00:02"),
                        jsonPath("$.srcPort").value("12345"),
                        jsonPath("$.dstPort").value("80")
                ));
    }
    @Test
    void whenGivenPacketRequest_withNullPacketStatId_thenCreatePacketFailed() throws Exception {
        PacketRequestDto packetRequestDto = PacketCreateData.builder().packetStatId(null).validBuilder();
        String payload = TestDataUtil.prepareRequestBody(packetRequestDto);
        mockMvc.perform(
                        post(TestDataUtil.PACKET_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(payload)
                )
                .andExpect(matchAll(
                        status().is(HttpStatus.SC_BAD_REQUEST),
                        header().exists("Content-Type"),
                        jsonPath("$.message",is("Packet statistics must not be null or empty"))
                ));
    }

}