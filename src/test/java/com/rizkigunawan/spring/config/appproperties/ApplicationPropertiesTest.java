package com.rizkigunawan.spring.config.appproperties;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

@SpringBootTest(classes = {
    ApplicationPropertiesTest.TestApplication.class
})
public class ApplicationPropertiesTest {
    
    // Environment adalah bagian dari spring boot untuk otomatis 
    // mengambil isi dari file application.properties
    // Spring akan otomatis mencari suatu property dari application.properties
    // atau di system variables.
    @Autowired
    Environment environment;

    @Test
    void testApplicationProperties() {
        String property = environment.getProperty("spring.application.name");
        Assertions.assertEquals("Belajar Spring Boot Config Properties", property);
    }

    @SpringBootApplication
    public static class TestApplication {
    }
        
}
