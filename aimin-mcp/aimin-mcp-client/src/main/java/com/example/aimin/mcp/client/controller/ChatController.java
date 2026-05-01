package com.example.aimin.mcp.client.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;

    private final ToolCallbackProvider toolCallbackProvider;

    @RequestMapping("/qa")
    public CompletableFuture<String>  qa(String message) {
      // 异步执行：把AI任务丢到后台线程，主线程直接释放
        return CompletableFuture.supplyAsync(() -> {
            // 这一段在【异步线程】执行，不阻塞主线程
            return chatClient.prompt(message).call().content();
        });    }

    @RequestMapping("/qa2")
    public Flux<String> qa2(String message) {
        return chatClient.prompt(message).stream().content();
    }

    @GetMapping("/tools")
    public String tools() {
        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        for (ToolCallback toolCallback : toolCallbacks) {
            System.out.println(toolCallback.getToolDefinition().name());
            System.out.println(toolCallback.getToolDefinition().description());
            System.out.println(toolCallback.getToolDefinition().inputSchema());
        }
        return "success";
    }

}
