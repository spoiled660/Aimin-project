package com.example.aimin.admin.controller.drug;

import com.example.aimin.admin.controller.feign.DrugFeignClient;
import com.example.aimin.base.response.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/drug")
@RequiredArgsConstructor
public class DrugController {

    private final DrugFeignClient drugFeignClient;

    @RequestMapping("/getAll")
    public Result<?> getAll(){
        return drugFeignClient.list();
    }
}
