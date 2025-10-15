package org.example.mybatis01helloworld.Entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
@TableName("t_emp")
@Data
public class Employee {
    @TableId(value = "id", type = IdType.AUTO)//需要手动设置自增，否则将会是一个很长的数字
    private Integer id;
    private String empName;
    private Integer age;
    private Double empSalary;
}
