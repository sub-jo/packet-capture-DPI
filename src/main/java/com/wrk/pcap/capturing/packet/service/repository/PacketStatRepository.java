package com.wrk.pcap.capturing.packet.service.repository;

import com.wrk.pcap.capturing.packet.service.models.PacketStat;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacketStatRepository extends CrudRepository<PacketStat,Long>, QuerydslPredicateExecutor<PacketStat> {
}
