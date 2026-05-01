package com.example.aimin.ai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.deepseek.DeepSeekAssistantMessage;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.DeepSeekChatOptions;
import org.springframework.ai.deepseek.api.DeepSeekApi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Map;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {
    private final DeepSeekChatModel chatModel;

    private final ChatClient chatClient;



//    这段代码意味着所有ID为1的对话共享同一个记忆上下文
//    AI能记住这个会话ID下的所有历史对话
    @GetMapping("/ai")
    public String generateChatClient(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message){
        return chatClient.prompt(message)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID,1))
                .call().content();
    }



    @GetMapping("/stream")
    public Flux<String> generateStream(@RequestParam("message") String message) {
       return chatClient
               .prompt()
               .system("你是一个医疗问诊助手,你会根据用户的问题,提供相关的医疗咨询.拒绝回答非医疗相关的问题")
               .user(message)
               .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID,1))
               .stream().content();
    }


}
