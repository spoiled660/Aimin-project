package com.example.aimin.auth.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.aimin.ds.annotation.DictTranslate;
import com.github.yulichang.annotation.EntityMapping;
import lombok.Data;

import java.util.List;

@Data
@TableName("t_user")
public class User {
    private int id;
    @TableField("username")
    private String name;
    @TableField("password")
    private String password;
    @TableField(exist = false)
    @EntityMapping(thisField = "pid",joinField = "id")
    private User parent;
    @TableField("pid")
    private int pid;
    @TableField("sex")
    @DictTranslate(valueTo = "sexName")
    private int sex;
    @TableField(exist = false)
    private String sexName;

    @TableField(exist = false)
    @EntityMapping(thisField = "id",joinField = "userId")
    private List<Address> addressesList;

    @TableLogic
    private int deleted;
}
