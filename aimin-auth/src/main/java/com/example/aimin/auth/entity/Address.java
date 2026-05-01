package com.example.aimin.auth.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_address")
public class Address {
    private Long id;
    private int userId;
    private String city;
    private String address;
}
