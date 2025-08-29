package com.wrk.pcap.capturing.packet.service.repository;

import com.wrk.pcap.capturing.packet.service.models.Packet;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacketRepository extends CrudRepository<Packet,Long>, QuerydslPredicateExecutor<Packet> {
}
