package org.example.springbootblack.Service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import org.example.springbootblack.Entity.User;
import org.example.springbootblack.Service.UserService;
import org.example.springbootblack.mapper.UserMapper;
import org.example.springbootblack.utils.Md5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService  {
    @Autowired
    private UserMapper userMapper;
    @Override
    public User findByUsername(String username) {
        User user=userMapper.findByUsername(username);
        return user;
    }

    @Override
    public void register(String username, String password) {
        String md5String = Md5Util.getMD5String(password);
        userMapper.add(username,md5String);

    }
    public User findById(Integer id) {
        User user=userMapper.selectById(1);
        return user;
    }
}
