package org.example.springmvc2test.Entity;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
//数据校验步骤，1导入校验包，2添加注解，3告诉spring开始校验
//如果校验不通过则目标方法不执行
//在@Vaild参数后面紧跟一个BindingResult参数，绑定校验结果,
// 现在不用上面这个了，推荐用全局异常处理器处理校验不通过的情况
//具体例子看Controller里的41行
@Data
public class EmployeeAddVo {
    //前端不需要传入id，因为id是自增的，由数据库生成
    @NotBlank(message = "姓名不能为空")//添加这个注解，非空字符串：表示该字段不能为 null 或空字符串
// 不允许空白字符：除了 null 和空字符串外，也不允许只包含空白字符（如空格、制表符等）
// 适用于字符串类型：通常用于 String 类型的字段
    //@NotNull//添加这个注解，表示该字段不能为空
    //@NotEmpty//添加这个注解，表示该字段不能为空，空格也不行
    private String name;
    @NotNull(message = "年龄不能为空")
    @Max(value = 150, message = "年龄不能大于150")
    @Min(value = 18, message = "年龄不能小于18")
    private Integer age;
    @Email(message = "邮箱格式不正确")
    private String email;
    private String gender;
    private String address;
    private BigDecimal salary;
}
