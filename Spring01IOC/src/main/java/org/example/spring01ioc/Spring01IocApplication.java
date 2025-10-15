package org.example.spring01ioc;

import org.example.spring01ioc.基础测试.Controller.UserController;
import org.example.spring01ioc.基础测试.Entity.Cat;
import org.example.spring01ioc.基础测试.Entity.Dog;
import org.example.spring01ioc.基础测试.Entity.Person;
import org.example.spring01ioc.基础测试.Entity.User2;
import org.example.spring01ioc.基础测试.dao.DeliveryDao;
import org.example.spring01ioc.基础测试.dao.UserDao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Repository;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

@SpringBootApplication
public class Spring01IocApplication {

//    public static void main(String[] args) {
//        SpringApplication.run(Spring01IocApplication.class, args);
//    }
//spring中为我们提供了快捷的MVC分层注解（给人看）
//@Controller 控制器层，负责处理请求，返回响应
//@Service 服务层，业务逻辑层，处理业务逻辑
//@Repository 持久层，数据访问层，处理数据持久化
//@Component 组件，将类加入到容器中，默认单实例，可通过name属性指定名字，可通过scope属性指定作用域，可以替换上面其他的注解
//@Import(***.class) 引入其他配置类，将其他配置类中的组件导入到当前配置类中,配置类只要导入一次就行，因为组件是单实例的，为了代码规范可以专门创建一个Appconfig用来存放这些注解导入进来的类
//@Scope("prototype" 非单实例)("singleton" 单实例(不用scope时默认的时候是这个))主要用前两个("request" 同一个请求单实例)("session" 同义词会话单实例) 作用域，可以指定组件的作用域，单例、原型、会话、请求、全局、websocket等、
    //正常情况下默认为单实例singleton，即不管获取多少次组件都是同一个（即地址相同），
    // 并且在容器创建完成之前，该单实例对象就已经创建完毕（如若在构造方法中打印一句话，
    // 这句话会在容器创建完成之前打印出来），但如果使用prototype，那就不再是单实例，
    // 也就是说如果两次获取同一个组件，那这两个组件就不再是同一个（地址不相同），
    // 同时容器启动的时候也不会创建非单实例组建的对象，什么时候获取就什么时候创建
//@lazy 懒加载，容器启动时，不创建对象，第一次使用对象时才创建对象，可以配合@Scope（“singleton”）使用，这样就可以实现单实例同时在第一次使用对象时才创建对象的功能

//@Autowired//自动装配，自动从IOC容器中获取对象,自动通过getBean方法获取对象
//        //自动装配流程：优先按照类型匹配（UserService），如果找到多个，再按照名称匹配（userService）
//        //如果类型有且只有一个，那名字无所谓，直接按照类型匹配
//        //如果此类型有多个，那按照名称匹配
//只能装备被@Bean注解注释的组件
//@Resource也是自动装配，和Autowired一样，唯一的区别就是，Autowired只认Spring框架，
// 而Resource是java接口规范，可以应用在任意框架中，也就是说如果有一天不用Spring框架了，
// 那AutoWired注解全部失效，而Resource依旧生效，不过现实中Spring一家独大，基本不会用其他框架的，
// 所以他俩用哪个都可以，不过Autowired还有一个判断为空的功能，而Resource没用，所以还是用AutoWired就好了


//@Value
// 1.@Value("字面值")直接赋值
// 2.@Value("${属性名}")可以动态从配置文件中获取属性值，
// 例如配置文件中有dog.age=10，则可以通过@Value("${dog.age}")获取10
//3.@Value("#{表达式}")可以执行表达式，例如@Value("#{1+1}")可以获取2

    public static void main(String[] args) throws IOException {

        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc="+ioc);
        System.out.println("====================");
        //获取容器所有组建的名字
//        String[] beanNames = ioc.getBeanDefinitionNames();
//        for (String beanName : beanNames) {
//            System.out.println(beanName);
//        }
    //获取容器中的组件对象,精确获取某个组件
    //组件四大特性：名字 类型 对象 作用域
        //从组件中获取名字，若组件不存在，则抛出异常
        //组件存在，但不唯一，若只要一个则抛出异常，但如果都要则正常
        //组件存在且唯一，则返回组件对象

        //按照组件名字获取对象，组件名字唯一
//        Object bean = ioc.getBean("02");
        Person bean = (Person) ioc.getBean("zhangsan1");
        System.out.println("对象="+bean);
        //按照组件类型获取对象(如果有多个person对象，则报错，若有多个还只想要一个，那就用组件名字获取)
//        Person person = ioc.getBean(Person.class);
//        System.out.println("对象="+person);
        //按照组件类型获取所有对象
        Map<String, Person> beansOfType = ioc.getBeansOfType(Person.class);
        System.out.println("对象="+beansOfType);

        //按照类型+名字获取对象
        Person bean1=ioc.getBean("zhangsan1", Person.class);
        System.out.println("对象="+bean1);
        //通过条件注解判断是否创建组件对象，只有满足条件的才会创建对象
        Map<String, Dog> beansOfType1 = ioc.getBeansOfType(Dog.class);
        System.out.println("对象="+beansOfType1);
        System.out.println("===============================");

        //通过@Autowired自动装配进来，如果没用@Autowired，则返回空值
        UserController userController = ioc.getBean(UserController.class);
        System.out.println("对象="+userController);

        //利用有参构造器自动注入，强制spring创建对象时传入参数
        UserDao userDao = ioc.getBean(UserDao.class);
        System.out.println("对象="+userDao);

        //
        Cat cat = ioc.getBean(Cat.class);
        System.out.println("对象="+cat);
        
        //获取文件
        File file = ResourceUtils.getFile("classpath:4a6f1abce4fea718bf5fe4ecb56f8bcd60eecab8 (1).jpg");
        System.out.println("文件="+file);
        int avaliable = new FileInputStream(file).available();
        System.out.println("文件大小="+avaliable);


        //测试profile注解，此例子为查看当前为哪个环境源
        DeliveryDao dao=ioc.getBean(DeliveryDao.class);
        dao.saveDelivery();


        //测试生命周期
        User2 user2 = ioc.getBean(User2.class);
        System.out.println("对象="+user2);
    }

//    //创建一个自己的组件并通过Bean注解注册到容器中
//    @Bean("zhangsan1")//给组件起个名字
//    public Person zhangsan(){
//        Person person = new Person();
//        person.setName("zhangsan");
//        person.setAge(25);
//        person.setSex("男");
//        return person;
//    }
//    @Bean("lisi1")//给组件起个名字
//    public Person lisi(){
//        Person person = new Person();
//        person.setName("lisi");
//        person.setAge(24);
//        person.setSex("男");
//        return person;
//    }


////容器启动过程中就会创建组件对象，单实例特性
//// 所有组件默认单实例，每次直接从容器中获取，容器提前会创建
//    public static void main(String[] args) {
//        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
//        System.out.println("ioc="+ioc);
//        System.out.println("=========");
//        Dog bean=ioc.getBean(Dog.class);
//        System.out.println("对象="+bean);
//    }
//    @Bean("dog")
//    public Dog dog(){
//        return new Dog();
//}


}
