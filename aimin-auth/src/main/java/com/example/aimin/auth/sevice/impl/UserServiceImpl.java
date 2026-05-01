package com.example.aimin.auth.sevice.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.aimin.auth.dto.UserDTO;
import com.example.aimin.auth.entity.Address;
import com.example.aimin.auth.entity.User;
import com.example.aimin.auth.mapper.UserMapper;
import com.example.aimin.auth.sevice.UserService;

import com.github.yulichang.wrapper.MPJLambdaWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserMapper userMapper;

    @Override
    public List getUserListJoinAddress(int userId) {
        MPJLambdaWrapper<User> wrapper = new MPJLambdaWrapper<User>()
                .selectAll(User.class) //查询user表所有字段
                .select(Address::getCity,Address::getAddress)
                .leftJoin(Address.class,Address::getUserId,User::getId);

        List<UserDTO> userList=userMapper.selectJoinList(UserDTO.class,wrapper);

        return userMapper.selectJoinList(UserDTO.class,wrapper);
    }
}
