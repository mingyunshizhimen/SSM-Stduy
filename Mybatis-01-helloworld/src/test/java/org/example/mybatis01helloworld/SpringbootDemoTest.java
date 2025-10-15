package org.example.mybatis01helloworld;

import org.example.mybatis01helloworld.SpringBootDemo.TestProperties;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
 class SpringbootDemoTest {
    @Autowired
    private TestProperties testProperties;
    @Test
    void testProperties() {
        System.out.println( testProperties);
    }
}
