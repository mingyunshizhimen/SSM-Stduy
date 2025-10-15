package org.example.springmvc2test.vo对接前端用的Entity存在数据检验.resp返回给前端;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class EmployeeRespVo {

        private Integer id;
        private String name;
//        private Integer age;//加入我不想age显示给前端，那么我在vo中将age字段删除
        //具体实例代码看EmployeeControllergetAll2方法
        private String email;
        private String gender;
        private String address;
        private BigDecimal salary;

}
