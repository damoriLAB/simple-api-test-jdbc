package com.zzorg.apps.web.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class JsonConfig {
    public static ObjectMapper get() {
        ObjectMapper mapper = new ObjectMapper();

        // Suporte a LocalDate / LocalDateTime
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Definição de formato padrão
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        SimpleModule timeModule = new SimpleModule();
        timeModule.addSerializer(LocalDate.class, new ToStringSerializer(dateFormatter.getClass()));
        timeModule.addSerializer(LocalDateTime.class, new ToStringSerializer(dateTimeFormatter.getClass()));
        mapper.registerModule(timeModule);

        // Ignora campos nulos
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        // Aplica globalmente no Javalin
        return mapper;
    }
}
