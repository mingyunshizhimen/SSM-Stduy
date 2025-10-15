package org.example.spring01ioc.基础测试.Service;

import jakarta.annotation.Resource;
import org.example.spring01ioc.基础测试.dao.UserDao;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Resource//@Resource也是自动装配，和Autowired一样，唯一的区别就是，Autowired只认Spring框架，
    // 而Resource是java接口规范，可以应用在任意框架中，
    // 也就是说如果有一天不用Spring框架了，那AutoWired注解全部失效，
    // 而Resource依旧生效，不过现实中Spring一家独大，基本不会用其他框架的，所以他俩用哪个都可以，
    // 不过Autowired还有一个判断为空的功能，而Resource没用，所以还是用AutoWired就好了
    UserDao userDao;
}
