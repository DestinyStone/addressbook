package com.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.entity.User;
import com.mapper.UserMapper;
import com.service.IUserService;
import com.util.Result;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Objects;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Override
    public Result register(User user) {
        // 验证参数
        if (!StringUtils.hasText(user.getUsername()) || !StringUtils.hasText(user.getPassword())) {
            return Result.error("用户名和密码不能为空");
        }

        // 检查用户名是否已存在
        User existingUser = getUserByUsername(user.getUsername());
        if (existingUser != null) {
            return Result.error("用户名已存在");
        }

        // 密码加密
        user.setPassword(user.getPassword());

        // 保存用户
        if (save(user)) {
            return Result.success("注册成功");
        } else {
            return Result.error("注册失败");
        }
    }

    @Override
    public Result login(User user) {
        // 验证参数
        if (!StringUtils.hasText(user.getUsername()) || !StringUtils.hasText(user.getPassword())) {
            return Result.error("用户名和密码不能为空");
        }

        // 查询用户
        User dbUser = getUserByUsername(user.getUsername());
        if (dbUser == null) {
            return Result.error("用户不存在");
        }

        // 验证密码
        if (Objects.equals(user.getPassword(), dbUser.getPassword())) {
            // 登录成功，返回用户信息（不包含密码）
            dbUser.setPassword(null);
            return Result.success("登录成功", dbUser);
        } else {
            return Result.error("密码错误");
        }
    }

    @Override
    public User getUserByUsername(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username).eq("deleted", 0);
        return getOne(queryWrapper);
    }
}
