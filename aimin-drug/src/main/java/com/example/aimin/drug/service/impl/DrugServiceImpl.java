package com.example.aimin.drug.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.aimin.drug.entity.Drug;
import com.example.aimin.drug.mapper.DrugMapper;
import com.example.aimin.drug.service.DrugService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 药品表，用于存储具体药品的信息和库存状态 服务实现类
 * </p>
 *
 * @author root
 * @since 2026/03/18
 */
@Service
public class DrugServiceImpl extends ServiceImpl<DrugMapper, Drug> implements DrugService {

    @Override
    @Cacheable(value = "drugCache",key = "#categoryId")
    public List<Drug> findDrugByCategoryId(Integer categoryId) {
        LambdaQueryWrapper<Drug> eq=new LambdaQueryWrapper<Drug>().eq(Drug::getCategoryId,categoryId);
        return list(eq);
    }
}
