package com.example.aimin.auth.sevice;


import com.example.aimin.auth.dto.UserDTO;
import com.example.aimin.auth.entity.User;
import com.github.yulichang.extension.mapping.base.MPJDeepService;

import java.util.List;

public interface UserService extends MPJDeepService<User> {
    List<UserDTO> getUserListJoinAddress(int userId);
}
