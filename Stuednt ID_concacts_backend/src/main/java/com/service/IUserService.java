package com.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.entity.User;
import com.util.Result;

public interface IUserService extends IService<User> {

    Result register(User user);

    Result login(User user);

    User getUserByUsername(String username);
}
