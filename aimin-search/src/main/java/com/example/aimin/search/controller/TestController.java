package com.example.aimin.search.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("test")
@RequiredArgsConstructor
public class TestController {
    private final ElasticsearchTemplate elasticsearchTemplate;

    @RequestMapping("/create")
    public String create(){
//        elasticsearchTemplate.indexOps();
        return "success";
    }
}
