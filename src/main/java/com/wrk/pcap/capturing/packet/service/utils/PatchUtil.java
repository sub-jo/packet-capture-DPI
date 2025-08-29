package com.wrk.pcap.capturing.packet.service.utils;

import java.lang.reflect.Field;

public class PatchUtil {
    public static <T> T mergePatch(T patchObj, T originalObj) {
        if(patchObj == null || originalObj == null)
        {
            throw new IllegalArgumentException("Objects must not be null");
        }
        Class<?> clazz = patchObj.getClass();
        for(Field field : clazz.getDeclaredFields()){
            field.setAccessible(true);
            try {
                Object patchValue = field.get(patchObj);
                if(patchValue != null){
                    field.set(originalObj, patchValue);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Error accessing field: " + field.getName(), e);
            }
        }
        return originalObj;
    }
}
