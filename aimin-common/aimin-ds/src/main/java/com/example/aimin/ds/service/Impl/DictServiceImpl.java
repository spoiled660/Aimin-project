package com.example.aimin.ds.service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.aimin.ds.entity.Dict;
import com.example.aimin.ds.mapper.DictMapper;
import com.example.aimin.ds.service.DictService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 系统通用字典表 服务实现类
 * </p>
 *
 * @author root
 * @since 2026/03/14
 */
@Service
public class DictServiceImpl extends ServiceImpl<DictMapper, Dict> implements DictService {

}
