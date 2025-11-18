package com.rizkigunawan.spring.config.springbootmessagesource;

import java.util.Locale;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;
import org.springframework.stereotype.Component;

import lombok.Setter;

@SpringBootTest(classes = {
    SpringBootMessageSourceTest.TestApplication.class
})
public class SpringBootMessageSourceTest {

    @Autowired
    private TestApplication.SampleResource sampleResource;

    @Test
    void testSayHello() {
        Assertions.assertEquals("Hello Rizki", sampleResource.sayHello(Locale.ENGLISH));
        Assertions.assertEquals("Halo Rizki", sampleResource.sayHello(Locale.of("in_ID")));
    }
    
    @SpringBootApplication
    public static class TestApplication {

        @Component
        public static class SampleResource implements MessageSourceAware {
            
            @Setter
            private MessageSource messageSource;

            public String sayHello(Locale locale) {
                // Otomatis mencari file dengan nama messages.properties dan messages_[kode].properties
                return messageSource.getMessage("hello", new Object[]{"Rizki"}, locale);
            }

        }

    }

}
