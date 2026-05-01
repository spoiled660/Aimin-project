package com.example.aimin.satoken;

import cn.dev33.satoken.config.SaTokenConfig;
import com.example.aimin.satoken.admin.AdminStpUtil;
import com.example.aimin.satoken.user.UserStpUtil;

public class StpUtilConfig {
    public void init(){
        SaTokenConfig adminConfig = new SaTokenConfig();
        adminConfig.setTokenName("aimin-admin-token");
        adminConfig.setTimeout(2592000);
        adminConfig.setActiveTimeout(-1L);
        adminConfig.setIsConcurrent(false);
        adminConfig.setIsShare(true);
        adminConfig.setIsLog(true);
        adminConfig.setTokenStyle("random-64");
        adminConfig.setIsWriteHeader(false);
        AdminStpUtil.stpLogic.setConfig(adminConfig);

        SaTokenConfig userConfig = new SaTokenConfig();
        userConfig.setTokenName("aimin-auth-token");
        userConfig.setTimeout(2592000);
        userConfig.setActiveTimeout(-1);
        userConfig.setIsConcurrent(false);
        userConfig.setIsShare(true);
        userConfig.setIsLog(true);
        userConfig.setTokenStyle("random-64");
        userConfig.setIsWriteHeader(false);
        UserStpUtil.stpLogic.setConfig(userConfig);
    }
}
