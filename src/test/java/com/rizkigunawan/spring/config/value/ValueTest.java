package com.rizkigunawan.spring.config.value;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

import lombok.Getter;

@SpringBootTest(classes = ValueTest.TestApplication.class)
public class ValueTest {

    @Autowired
    private TestApplication.ApplicationProperties applicationProperties;

    @Autowired
    private TestApplication.SystemProperties systemProperties;

    @Test
    void testValue() {
        Assertions.assertEquals("Belajar Spring Boot Config Properties", applicationProperties.getName());
        Assertions.assertEquals("1.0.0", applicationProperties.getVersion());
        Assertions.assertEquals(false, applicationProperties.getIsProductionMode());
    }

    @Test
    void testSystemProperties() {
        Assertions.assertEquals("C:\\Program Files\\Java\\jdk-25", systemProperties.getJavaHome());
    }

    @SpringBootApplication
    public static class TestApplication {

        @Component
        @Getter
        public static class SystemProperties {

            @Value("${JAVA_HOME}")
            private String javaHome;
            
        }

        @Component
        @Getter
        public static class ApplicationProperties {

            @Value("${spring.application.name:Default Name}")
            private String name;

            @Value("${spring.application.version:Default Version}")
            private String version;
            
            @Value("${spring.is-production-mode:false}")
            private Boolean isProductionMode;

        }

    }

}
