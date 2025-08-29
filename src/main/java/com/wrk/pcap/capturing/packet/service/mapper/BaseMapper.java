package com.wrk.pcap.capturing.packet.service.mapper;

public interface BaseMapper<D,E> {
    D toDto(E entity);
    E toEntity(D dto);
}
