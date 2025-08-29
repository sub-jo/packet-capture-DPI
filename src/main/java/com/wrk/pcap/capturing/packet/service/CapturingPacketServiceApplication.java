package com.wrk.pcap.capturing.packet.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@ComponentScan(basePackages = {"com.wrk.pcap.*"})
public class CapturingPacketServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CapturingPacketServiceApplication.class, args);
	}

}
