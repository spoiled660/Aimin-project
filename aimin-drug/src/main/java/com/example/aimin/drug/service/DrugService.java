package com.example.aimin.drug.service;

import com.example.aimin.drug.entity.Drug;
import com.github.yulichang.extension.mapping.base.MPJDeepService;

import java.util.List;

/**
 * <p>
 * 药品表，用于存储具体药品的信息和库存状态 服务类
 * </p>
 *
 * @author root
 * @since 2026/03/18
 */
public interface DrugService extends MPJDeepService<Drug> {

    List<Drug> findDrugByCategoryId(Integer categoryId);
}
