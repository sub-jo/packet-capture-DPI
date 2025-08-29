package com.wrk.pcap.capturing.packet.service.dataBuilder;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer;
import org.junit.jupiter.params.converter.JavaTimeConversionPattern;
import org.testcontainers.shaded.org.apache.commons.lang3.RandomStringUtils;

import java.time.OffsetDateTime;

public class TestDataUtil {
    public static final String PACKET_PATH = "/packet";
    public static final String JSON_CONTENT_TYPE_HEADER = "application/json;charset=utf-8";
    public static final String JSON_ACCEPT_HEADER = "application/json;charset=utf-8";


    private TestDataUtil() {
    }
    public static OffsetDateTime getOffsetDateTime() {
        return OffsetDateTime.now();
    }
    public static String generateRandomString(){
        return RandomStringUtils.randomAlphanumeric(10);
    }
    public static <T> String prepareRequestBody(T payload) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper()
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
                .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        return mapper.writeValueAsString(payload);
    }

}
