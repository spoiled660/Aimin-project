package com.example.aimin.ai.service;

import com.example.aimin.ai.document.Msg;

import java.util.List;

public interface MsgService {

    /**
     * 根据会话ID查找消息
     * @param conversationId 会话ID
     * @param lastN 最后N条消息
     * @return 消息列表
     */
    List<Msg> findByConversationId(String conversationId);
}
