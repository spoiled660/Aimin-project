package com.example.aimin.satoken.user;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpLogic;

public class UserStpUtil {
    public static StpLogic stpLogic = new StpLogic("user");

    public static final String PC="PC";
    public static final String MINI="MINI";

//    小程序登录
    public static SaTokenInfo miniLogin(String key){
        SaLoginModel config=new SaLoginModel();
        config.setIsWriteHeader(false);
        config.setDevice(MINI);
        stpLogic.login(config,key);
        return stpLogic.getTokenInfo();
    }

//    pc端登录
    public static  void pcLogin(String key){
        SaLoginModel config=new SaLoginModel();
        config.setIsWriteHeader(false);
        config.setDevice(PC);
        stpLogic.login(config,key);
    }
}
