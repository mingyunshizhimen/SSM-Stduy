package org.example.mybatis01helloworld;

import lombok.extern.slf4j.Slf4j;
import org.example.mybatis01helloworld.SpringBootDemo.TestProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
//测试日志
@SpringBootTest
@Slf4j
class LogginTest {

    @Test
    void testProperties() {
        System.out.println("测试日志");
        log.info("信息日志--------");
        log.debug("调试日志--------");
        log.error("错误日志--------");
        log.warn("警告日志--------");
          }
}
