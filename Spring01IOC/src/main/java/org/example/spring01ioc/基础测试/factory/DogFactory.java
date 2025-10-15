package org.example.spring01ioc.基础测试.factory;

import org.example.spring01ioc.基础测试.Entity.Dog;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;
//场景：创建某些对象如果很复杂的话，可以通过工厂模式来创建对象
//factoryBean在容器中放的组建的类型，是接口中泛型指定的类型，例如Dog，组建的名字时工厂自己的名字，例如DogFactory
@Component
public class DogFactory implements FactoryBean<Dog> {
    @Override
    //调用此方法给容器中制造对象
    public Dog getObject() throws Exception {
        Dog dog = new Dog();
        return dog;
    }
//说明造的东西的类型
    @Override
    public Class<?> getObjectType() {
        return Dog.class;
    }
//是否为单例。默认是单例
    @Override
    public boolean isSingleton() {
        return FactoryBean.super.isSingleton();
    }
}
