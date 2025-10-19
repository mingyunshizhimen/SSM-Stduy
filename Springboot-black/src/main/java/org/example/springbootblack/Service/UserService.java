package org.example.springbootblack.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.springbootblack.Entity.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService extends IService<User> {
    // 根据用户名查询用户
    User findByUsername(String username);
    // 注册
    void register(String username, String password);
    public User findById(Integer id);
}
