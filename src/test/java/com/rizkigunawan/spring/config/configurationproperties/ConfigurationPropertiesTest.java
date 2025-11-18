package com.rizkigunawan.spring.config.configurationproperties;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.convert.ApplicationConversionService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.core.convert.ConversionService;

import com.rizkigunawan.spring.config.converter.StringToDateConverter;
import com.rizkigunawan.spring.config.properties.ApplicationProperties;
import com.rizkigunawan.spring.config.properties.Role;

import lombok.SneakyThrows;

@SpringBootTest(classes = {
    ConfigurationPropertiesTest.TestApplication.class
})
public class ConfigurationPropertiesTest {

    @Autowired
    private ApplicationProperties applicationProperties;

    @Test
    @SneakyThrows
    void testConfigurationProperties() {
        Assertions.assertEquals("Belajar Spring Boot Config Properties", applicationProperties.getName());
        Assertions.assertEquals("1.0.0", applicationProperties.getVersion());
        Assertions.assertEquals(false, applicationProperties.getIsProductionMode());
        Assertions.assertEquals("postgres", applicationProperties.getDatabase().getUsername());
        Assertions.assertEquals("postgres", applicationProperties.getDatabase().getPassword());
        Assertions.assertEquals("jdbc:contoh", applicationProperties.getDatabase().getUrl());
        Assertions.assertEquals(List.<String>of("products", "customers", "categories"), applicationProperties.getDatabase().getWhiteListTables());
        Assertions.assertEquals(
            Map.<String, Integer>of(
                "products", 100,
                "customers", 75,
                "categories", 80
            ), 
            applicationProperties.getDatabase().getMaxTablesSize()
        );
        Assertions.assertEquals(
            List.<Role>of(
                new Role("default", "Default Role"),
                new Role("guest", "Guest Role")
            ), 
            applicationProperties.getDefaultRoles()
        );
        Assertions.assertEquals(
            Map.<String, Role>of(
                "admin", new Role("admin", "Admin Role"),
                "finance", new Role("finance", "Finance Role")
            ), 
            applicationProperties.getRoles()
        );
        Assertions.assertEquals(Duration.ofSeconds(10L), applicationProperties.getDefaultTimeout());

        final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
        Assertions.assertEquals(DATE_FORMAT.parse("2025-11-18"), applicationProperties.getExpireDate());
    }
    
    @SpringBootApplication
    @EnableConfigurationProperties({
        ApplicationProperties.class
    })
    @Import({
        StringToDateConverter.class
    })
    public static class TestApplication {

        @Bean
        ConversionService conversionService(StringToDateConverter stringToDateConverter) {
          ApplicationConversionService applicationConversionService = new ApplicationConversionService();
          applicationConversionService.addConverter(stringToDateConverter);
          return applicationConversionService;
        }

    }

}
