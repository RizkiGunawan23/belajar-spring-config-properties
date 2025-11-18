package com.rizkigunawan.spring.config;

import java.io.IOException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

public class ResourceTest {
    
    @Test
    void testResource() throws IOException {
        ClassPathResource classPathResource = new ClassPathResource("/text/sample.txt");

        Assertions.assertNotNull(classPathResource);
        Assertions.assertTrue(classPathResource.exists());
        Assertions.assertNotNull(classPathResource.getFile());
        Assertions.assertNotNull(classPathResource.getFilename());
    }

}
