package com.example.aimin.drug.controller;

import com.example.aimin.base.response.Result;
import com.example.aimin.drug.entity.Drug;
import com.example.aimin.drug.service.DrugService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/drug")
@RequiredArgsConstructor
public class DrugController {
    private final DrugService drugService;

    @RequestMapping("/getAll")
    public Result<?> getAll(){
        List<Drug> list = drugService.list();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable String id){
        Drug byId = drugService.getById(id);
        return Result.success(byId);
    }

    @GetMapping("/categoryId/{categoryId}")
    public Result<?> findDrugByCategoryId(@PathVariable Integer categoryId){
       List<Drug> list=drugService.findDrugByCategoryId(categoryId);
       return Result.success(list);
    }
}
