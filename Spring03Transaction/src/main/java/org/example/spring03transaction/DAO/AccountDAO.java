package org.example.spring03transaction.DAO;

import org.example.spring03transaction.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Component
public class AccountDAO {
    @Autowired
     JdbcTemplate jdbcTemplate;

    public AccountDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //根据id修改用户余额
    //delta为扣减的金额
    @Transactional//事务注解,如果报错则全部回滚，否则正常提交
    public void updateBalanceByUsername(String username, BigDecimal delta){
        String sql="update account set balance=balance-? where username=?";
        jdbcTemplate.update(sql,delta,username);
    }

}
