package com.wrk.pcap.capturing.packet.service.utils;

import java.util.function.Function;

public class NullSafe {
    public static <T,R> R get(T obj, Function<T,R> mapper){
        return obj != null ? mapper.apply(obj) : null;
    }
}
