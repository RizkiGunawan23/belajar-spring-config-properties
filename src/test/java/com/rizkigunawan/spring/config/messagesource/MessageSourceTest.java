package com.rizkigunawan.spring.config.messagesource;

import java.util.Locale;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;

public class MessageSourceTest {

    private ApplicationContext applicationContext;

    private MessageSource messageSource;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(TestApplication.class);
        messageSource = applicationContext.getBean(MessageSource.class);
    }
    
    @SpringBootApplication
    public static class TestApplication {

        @Bean
        MessageSource messageSource() {
            ResourceBundleMessageSource resourceBundleMessageSource = new ResourceBundleMessageSource();
            resourceBundleMessageSource.setBasenames("my");
            return resourceBundleMessageSource;
        }

    }

    @Test
    void testDefaultLocale() {
        String message = messageSource.getMessage("hello", new Object[]{"Rizki"}, Locale.ENGLISH);
        Assertions.assertEquals("Hello Rizki", message);
    }
    
    @Test
    void testIndonesiaLocale() {
        String message = messageSource.getMessage("hello", new Object[]{"Rizki"}, Locale.of("in_ID"));
        Assertions.assertEquals("Halo Rizki", message);
    }

}
