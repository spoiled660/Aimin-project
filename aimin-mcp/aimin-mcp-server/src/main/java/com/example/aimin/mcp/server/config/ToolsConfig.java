package com.example.aimin.mcp.server.config;

import com.example.aimin.mcp.server.tools.TableInfoTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolsConfig {
    @Bean
    public ToolCallbackProvider toolConfig(TableInfoTool tableInfoTool) {
        return MethodToolCallbackProvider.builder().toolObjects(tableInfoTool).build();
    }

}
