package org.example.springbootblack.Controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.example.springbootblack.DTO.Password;
import org.example.springbootblack.Entity.Article;
import org.example.springbootblack.Entity.Result;
import org.example.springbootblack.Entity.User;
import org.example.springbootblack.Service.UserService;
import org.example.springbootblack.utils.JwtUtil;
import org.example.springbootblack.utils.Md5Util;
import org.example.springbootblack.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ClusterOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
  private UserService userService;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @PutMapping("/register")
    public Result register(String username, String password) {
        //查询用户
        User user =userService.findByUsername(username);
        if (user == null) {
            userService.register(username,password);
            return Result.success();
        }else{
            return Result.error("用户已存在");
        }
    }
    @GetMapping("/findById")
    public Result findById(Integer id) {
        //此处用的是mybatisplus提供的方法，实际上是调用了selectById方法
        User byUsername2 = userService.findById(id);
        return Result.success(byUsername2);
    }
    @PostMapping("/login")
    public Result<String> login(String username, String password){
        //根据用户名查询用户
        User loginUser=userService.findByUsername(username);
        //该用户是否存在
        if(loginUser==null){
            return Result.error("用户不存在");
        }
        //判断密码是否正确
        if(Md5Util.getMD5String(password).equals(loginUser.getPassword())){
            Map<String,Object> claims=new HashMap<>();
            claims.put("id",loginUser.getId());
            claims.put("username",loginUser.getUsername());
            String token = JwtUtil.genToken(claims);
            //存储token到redis中，设置过期时间为1小时
            ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();
            operations.set(token, token,1,TimeUnit.HOURS);
            return Result.success("登陆成功，给个jwt token令牌"+ token);
        }
        return Result.error("密码错误");
    }
    //调用此方法前记得先登陆一个用户用登录了的用户名去查找，因为需要token，而token是登陆才会有，而且是有时间限制的
    //如果过期了就重新登陆获取token然后获取新的token放在请求头里重试一次就有了
    @GetMapping("/userInfo")
    public Result<User> userInfo(){
        //从ThreadLocal中通过用户名获取详细用户信息
        Map<String,Object> map = ThreadLocalUtil.get();
        String username  = (String) map.get("username");
        User user = userService.findByUsername(username);
        return Result.success(user);
    }
    @PutMapping("/update")
    public Result updateUser(@RequestBody User user){
        //mybatisplus提供的更新方法
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        //要修改更新时间，所以要更新update_time字段
        updateWrapper.eq("id", user.getId())
                .set("update_time", LocalDateTime.now())
                .set("username", user.getUsername())
                .set("email", user.getEmail())
                        ;
        userService.update(updateWrapper);
        return Result.success();
    }
    //需要在请求头传token
    @PatchMapping("/updatePwd")//只修改密码，其他信息不变，部分修改用patch
    public Result<String> updatePwd(@RequestBody Password password,@RequestHeader("Authorization") String token){
        // 参数校验
        if (password.getOldPassword() == null || password.getNewPassword() == null || password.getConfirmPassword() == null) {
            return Result.error("密码信息不完整");
        }

        if (!password.getNewPassword().equals(password.getConfirmPassword())) {
            return Result.error("新密码与确认密码不一致");
        }

        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
        // 从 ThreadLocal 获取当前用户 ID（是根据token获取的，也就是说如果你使用id=3的用户登陆，
        // 传入的token也是id=3的用户的，那你再测试的时候不管写id等于几最后查出来都是id=3的用户，因为这个threadlocal是根据token获取的）
        Map<String, Object> claims = ThreadLocalUtil.get();
        Integer userId = (Integer) claims.get("id");
//        String username = (String) claims.get("username");

        // 查询当前用户
//        User currentUser = userService.findByUsername(username);
//        if (currentUser == null) {
//            return Result.error("用户不存在");
//        }
        User currentUser = userService.getById(userId);

        System.out.println("当前用户ID: " + userId);
        System.out.println("查询结果: " + currentUser);
        // 验证旧密码是否正确
        if (!Md5Util.getMD5String(password.getOldPassword()).equals(currentUser.getPassword())) {
            return Result.error("旧密码错误");
        }

        updateWrapper.eq("id", userId)
                .set("update_time", LocalDateTime.now())
                .set("password", Md5Util.getMD5String(password.getNewPassword()));
        userService.update(updateWrapper);
        //更新密码后应该删除Redis中对应的原token
          stringRedisTemplate.delete(token);
        return Result.success("密码修改成功");
    }
    }

