package org.example.springbootblack;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.example.springbootblack.JWT.JwtTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
 class TestJWT {
    @Test
        public void testGen(){
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", 1);
            claims.put("username", "张三");
            String token=JWT.create()
                    .withClaim("user", claims)//添加载荷
                    .withExpiresAt(new Date(System.currentTimeMillis()+1000*60*60*3))//过期时间
                    .sign(Algorithm.HMAC256("itheima"));//指定算法，配置密钥
            System.out.println(token);

        }


    @Test
    void testJWT() {
        //定义字符串模拟用户传过来的token
        //此token由上面的方法生成
        String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyIjp7ImlkIjoxLCJ1c2VybmFtZSI6IuW8oOS4iSJ9LCJleHAiOjE3NjA2MTY3NjB9.FTqEbNNbi-rloeeq5xFvph1JJE3mF_CZPWx9uWPVRq4";               ;
        JWTVerifier itheima = JWT.require(Algorithm.HMAC256("itheima")).build();
        DecodedJWT verify = itheima.verify(token);//验证token，生成一个解析后的JWT对象
        Map<String, Claim> claims = verify.getClaims();
        System.out.println( claims.get("user"));
    }
}
