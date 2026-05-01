package com.example.aimin.ai.config;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.deepseek.DeepSeekChatModel;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class ChatClientConfig {

    private final ChatStorageMemory chatMemory;

    private final VectorStore vectorStore;

//    1.配置模型
//    2.会话存储方案
    @Bean
    public ChatClient openAiChatClient(DeepSeekChatModel chatModel, ToolCallbackProvider provider) {
//        会话存储方案: 存储在内存中
//        ChatMemory chatMemory= MessageWindowChatMemory.builder().build();

        QuestionAnswerAdvisor qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder().similarityThreshold(0.4).topK(5).build())
                .build();
//        存储在mongoDB中
        MessageChatMemoryAdvisor chatMemoryAdvisor=MessageChatMemoryAdvisor.builder(chatMemory).build();
        return ChatClient.builder(chatModel)
                .defaultAdvisors(
                          chatMemoryAdvisor,
                           qaAdvisor,
                        new SimpleLoggerAdvisor()
                        )
                .defaultToolCallbacks(provider)
                .build();


    }

//    @Bean
//    public ChatClient openAiChatClient(OllamaChatModel chatModel) {
//      ChatMemory chatMemory= MessageWindowChatMemory.builder().build();
//        return ChatClient.builder(chatModel)
//                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
//                .build();
//    }
}
