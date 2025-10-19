package org.example.springbootblack.mapper;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.springbootblack.Entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    User findByUsername(String username);
    void add( String username,  @Param("password") String md5String);
}