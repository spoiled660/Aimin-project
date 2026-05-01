package com.example.aimin.ai.service.impl;

import com.example.aimin.ai.document.Msg;
import com.example.aimin.ai.service.MsgService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MsgServiceImpl implements MsgService {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<Msg> findByConversationId(String conversationId) {
        Query query=new Query();
        query.addCriteria(Criteria.where("conversationId").is(conversationId));
        return mongoTemplate.find(query,Msg.class);
    }
}
