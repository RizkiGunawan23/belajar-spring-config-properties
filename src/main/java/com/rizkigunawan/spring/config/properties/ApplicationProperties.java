package com.rizkigunawan.spring.config.properties;

import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

// Binding property di class ini dengan file application.properties secara otomatis.
// Ini adalah altenatif dari @Value
@ConfigurationProperties("spring.application")
@Getter
@Setter
public class ApplicationProperties {

    private String name;

    private String version;

    private Boolean isProductionMode;
    
    private DatabaseProperties database;

    private List<Role> defaultRoles;

    private Map<String, Role> roles;

    private Duration defaultTimeout;

    private Date expireDate;

}
