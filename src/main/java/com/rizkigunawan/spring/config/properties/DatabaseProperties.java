package com.rizkigunawan.spring.config.properties;

import java.util.List;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DatabaseProperties {
    
    private String username;

    private String password;

    private String url;

    private List<String> whiteListTables;

    private Map<String, Integer> maxTablesSize;

}
