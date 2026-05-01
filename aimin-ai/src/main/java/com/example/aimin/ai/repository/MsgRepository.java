package com.example.aimin.ai.repository;

import com.example.aimin.ai.document.Msg;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MsgRepository extends MongoRepository<Msg,String> {
}
