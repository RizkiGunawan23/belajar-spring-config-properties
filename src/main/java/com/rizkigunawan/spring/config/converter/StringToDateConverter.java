package com.rizkigunawan.spring.config.converter;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import lombok.SneakyThrows;

// Ini wajib diregistrasikan lewat method bean di spring boot application
// dengan return type ApplicationConversionService
@Component
public class StringToDateConverter implements Converter<String, Date> {
    
    private final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    @SneakyThrows
    public Date convert(String source) {
        return DATE_FORMAT.parse(source);
    }

}
