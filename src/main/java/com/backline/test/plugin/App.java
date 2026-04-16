package com.backline.test.plugin;

import com.fasterxml.jackson.databind.ObjectMapper;

public class App {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String serialize(Object obj) throws Exception {
        return MAPPER.writeValueAsString(obj);
    }

    public static void main(String[] args) throws Exception {
        System.out.println(serialize(java.util.Map.of("status", "ok")));
    }
}
