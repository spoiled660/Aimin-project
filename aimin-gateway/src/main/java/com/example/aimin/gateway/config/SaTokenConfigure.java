package com.example.aimin.gateway.config;

import cn.dev33.satoken.context.SaHolder;

import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import com.example.aimin.gateway.auth.StrategyFactory;
import com.example.aimin.satoken.admin.AdminStpUtil;
import com.example.aimin.satoken.user.UserStpUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SaTokenConfigure {
    // 注册 Sa-Token全局过滤器
    @Bean
    public SaReactorFilter getSaReactorFilter() {
        return new SaReactorFilter()
                // 拦截地址
                .addInclude("/**")    /* 拦截全部path */
                // 开放地址
                .addExclude("/aimin-auth/test/login")
                .addExclude("/aimin-auth/test/adminLogin")
                // 鉴权方法：每次访问进入
                .setAuth(obj -> {

                    String requestPath = SaHolder.getRequest().getRequestPath();
                    System.out.println("------ sa-全局认证--"+requestPath);
                    // 登录校验 -- 拦截所有路由，并排除/user/doLogin 用于开放登录
                    StrategyFactory.getStrategy(requestPath).checkAuth();
    })
                // 异常处理方法：每次setAuth函数出现异常时进入
                .setError(e -> {
                    System.out.println("---认证异常");
                    return SaResult.error(e.getMessage());
                })
                ;
    }
}
