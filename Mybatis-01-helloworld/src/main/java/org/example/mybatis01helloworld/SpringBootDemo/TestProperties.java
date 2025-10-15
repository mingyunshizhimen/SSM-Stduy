package org.example.mybatis01helloworld.SpringBootDemo;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "dog")
public class TestProperties {
    private String name;
    private int age;
    private String sex;
}
