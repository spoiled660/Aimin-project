package com.example.aimin.gateway.auth;

import org.springframework.util.AntPathMatcher;

import java.util.LinkedHashMap;
import java.util.Map;

public class StrategyFactory {

    private static final AntPathMatcher pathMatcher = new AntPathMatcher();

    private static final Map<String, LoginCheckStrategy> strategyMap = new LinkedHashMap<>();

    static {
        strategyMap.put("/aimin-auth/public/**", new PublicStrategy());
        strategyMap.put("/aimin-admin/public/**", new PublicStrategy());
        strategyMap.put("/aimin-auth/test/checkLogin", new UserAuthStrategy());
        strategyMap.put("/aimin-auth/test/checkAdminLogin", new AdminAuthStrategy());

    }

    public static LoginCheckStrategy getStrategy(String requestUri){

        // 遍历时保持插入顺序（关键改进）
        for (Map.Entry<String, LoginCheckStrategy> entry : strategyMap.entrySet()) {
            if (pathMatcher.match(entry.getKey(), requestUri)) {
                return entry.getValue();
            }
        }
        return new PublicStrategy(); // 默认策略
    }

    }

