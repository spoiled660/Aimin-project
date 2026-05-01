package com.example.aimin.ai;

import com.example.aimin.ai.config.oss.OssProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(OssProperties.class)
public class AiminAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiminAiApplication.class, args);
    }

}
