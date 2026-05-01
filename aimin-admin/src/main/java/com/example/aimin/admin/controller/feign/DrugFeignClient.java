package com.example.aimin.admin.controller.feign;

import com.example.aimin.base.response.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "aimin-drug",path = "/aimin-drug")
public interface DrugFeignClient {

    @RequestMapping(value = "drug/getAll",method = RequestMethod.GET)
    Result<?> list();

}
