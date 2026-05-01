package com.example.aimin.satoken;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class SaTokenAutoConfiguration {

    @Bean(initMethod = "init")
    public StpUtilConfig setSaTokenConfig(){
        return new StpUtilConfig();
    }
}
