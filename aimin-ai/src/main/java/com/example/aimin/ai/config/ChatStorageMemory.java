package com.example.aimin.ai.config;

import com.example.aimin.ai.document.Msg;
import com.example.aimin.ai.repository.MsgRepository;
import com.example.aimin.ai.service.MsgService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Component
public class ChatStorageMemory implements ChatMemory {

    private final MsgRepository msgRepository;

    private final MsgService msgService;

    @Override
    public void add(String conversationId, List<Message> messages) {
        for (Message message : messages) {
            Msg msg=new Msg(conversationId,message);
            log.info("add msg,type: {}, text: {}",message.getMessageType(),msg.getText());
            msgRepository.save(msg);
        }
    }

    @Override
    public List<Message> get(String conversationId) {
        List<Msg> list = msgService.findByConversationId(conversationId);
        return list.stream().map(Msg::toMessage).toList();
    }

    @Override
    public void clear(String conversationId) {

    }
}
