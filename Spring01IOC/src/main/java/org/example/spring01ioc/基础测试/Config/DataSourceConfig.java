package org.example.spring01ioc.基础测试.Config;
//测试profile注解例子
import org.example.spring01ioc.基础测试.DataSource.MyDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;

@Configuration
public class DataSourceConfig {
    //1定义环境标识，dev、test、prod
    //2激活环境表示，明确告诉spring当时处于什么环境
       //要是不说是什么环境则为默认的defalut环境，也要给default默认环境源添加组件不然会报错
       //利用条件注解，只在某种环境下激活一个组件
    //在配置文件中去配置当前应该是什么环境，需要什么环境就在配置文件中改为什么环境即可
    //例如配置环境中写的是dev，那么就会加载dev环境源的组件，如果是test环境，就会加载test环境源的组件，如果是prod环境，就会加载prod环境源的组件
    @Profile({"dev","default"})//括号里传入一个环境标识，当此环境被激活时，被注解的组件在会被加入容器
    //此注解还可以标在类上，即代表如果在此环境下，那这个类下的所有组件都会被激活
    @Bean
    public MyDataSource dev(){
        MyDataSource myDataSource = new MyDataSource();
        myDataSource.setUrl("jdbc:mysql://localhost:3306/dev");
        myDataSource.setUsername("root");
        myDataSource.setPassword("root");
        return myDataSource;
    }
    @Profile("test")
    @Bean
    public MyDataSource test(){
        MyDataSource myDataSource = new MyDataSource();
        myDataSource.setUrl("jdbc:mysql://localhost:3306/test");
        myDataSource.setUsername("root1");
        myDataSource.setPassword("root1");
        return myDataSource;
    }
    @Profile("prod")
    @Bean
    public MyDataSource prod(){
        MyDataSource myDataSource = new MyDataSource();
        myDataSource.setUrl("jdbc:mysql://localhost:3306/prod");
        myDataSource.setUsername("root2");
        myDataSource.setPassword("root2");
        return myDataSource;
    }
}
