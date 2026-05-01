package com.example.aimin.auth.controller;

import cn.dev33.satoken.config.SaTokenConfig;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.aimin.auth.dto.UserDTO;
import com.example.aimin.auth.entity.User;
import com.example.aimin.auth.sevice.UserService;
import com.example.aimin.satoken.admin.AdminStpUtil;
import com.example.aimin.satoken.user.UserStpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final UserService userService;

    private final RedisTemplate<String,Object>  redisTemplate;


    @GetMapping("/getAll")
    public String getAll(){
        return userService.list().toString();
    }

    @GetMapping("/join")
    public String join(){
        List<UserDTO> userListJoinAddress = userService.getUserListJoinAddress(1);
        for (Object listJoinAddress : userListJoinAddress) {
            System.out.println(listJoinAddress);
        }
        return "success";
    }

    @GetMapping("/join2")
    public String join2(){
        List<User> list = userService.listDeep(Wrappers.emptyWrapper());
        list.forEach(System.out::println);
        return "success";
    }

    @GetMapping("/redis")
    public String redis(){
        redisTemplate.opsForValue().set("name","zhangsan");
        return "success";
    }

//测试user用户登录/验证登录
    @GetMapping("/login")
    public String Login(){
        SaTokenInfo saTokenInfo = UserStpUtil.miniLogin("1");
        return saTokenInfo.getTokenValue();
    }

    @GetMapping("/checkLogin")
    public String checkLogin(){

        return "success";
    }

//    测试admin用户登录/验证登录
    @GetMapping("/adminLogin")
    public String adminLogin(){
        SaTokenInfo tokenInfo = AdminStpUtil.login("2");
        return tokenInfo.getTokenValue();
    }

    @GetMapping("/checkAdminLogin")
    public String checkAdminLogin(){

        return "success";
    }



}
