package com.example.aimin.gateway.auth;

import com.example.aimin.satoken.admin.AdminStpUtil;

public class AdminAuthStrategy implements LoginCheckStrategy {
    @Override
    public void checkAuth() {
        AdminStpUtil.stpLogic.checkLogin();
    }
}
