package com.rizkigunawan.spring.config.profileproperties;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
import org.springframework.test.context.ActiveProfiles;

import lombok.Getter;

@SpringBootTest(classes = {
    ProfilePropertiesTest.TestApplication.class
})
@ActiveProfiles({
    "production", "test"
})
public class ProfilePropertiesTest {
    
    @Autowired
    private TestApplication.ProfileProperties profileProperties;

    @Test
    void testProfileProperties() {
        Assertions.assertEquals("Default", profileProperties.getDefaultProperties());
        Assertions.assertEquals("Production", profileProperties.getProductionProperties());
        Assertions.assertEquals("Test", profileProperties.getTestProperties());
    }

    @SpringBootApplication
    public static class TestApplication {

        @Component
        @Getter
        public static class ProfileProperties {

            @Value("${spring.profiles.default:No Default}")
            private String defaultProperties;
            
            @Value("${spring.profiles.production:No Production}")
            private String productionProperties;
            
            @Value("${spring.profiles.test:No Test}")
            private String testProperties;

        }

    }

}
