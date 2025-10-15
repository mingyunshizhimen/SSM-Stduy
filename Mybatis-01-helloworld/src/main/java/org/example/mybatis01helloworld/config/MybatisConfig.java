package org.example.mybatis01helloworld.config;

import com.github.pagehelper.PageInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class MybatisConfig {
    @Bean
    PageInterceptor pageInterceptor() {
        //创建分页插件对象
        PageInterceptor pageInterceptor = new PageInterceptor();
        //设置参数
        Properties properties = new Properties();
        //分页合理化
        properties.setProperty("helperDialect", "mysql");
        //设置最大单页限制数量，默认值为500
        properties.setProperty("pageSizeZero", "true");
        //设置默认的页面大小
        properties.setProperty("defaultPageSize", "10");
        //设置请求参数
        properties.setProperty("paramName", "page");
        //设置请求参数的默认值
        properties.setProperty("paramValue", "1");
        //是否开启count查询
        properties.setProperty("countSql", "true");
        //是否支持通过Mapper接口参数来传递分页参数
        properties.setProperty("supportMethodsArguments", "true");
        //是否开启分页合理化，默认false
               properties.setProperty("reasonable", "true");
        pageInterceptor.setProperties(properties);
        return pageInterceptor;
    }
}
