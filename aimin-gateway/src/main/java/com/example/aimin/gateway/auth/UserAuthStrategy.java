package com.example.aimin.gateway.auth;

import com.example.aimin.satoken.user.UserStpUtil;

public class UserAuthStrategy implements  LoginCheckStrategy{
    @Override
    public void checkAuth() {
        UserStpUtil.stpLogic.checkLogin();
    }
}
