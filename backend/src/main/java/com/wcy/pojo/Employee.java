package com.wcy.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private Integer id;
    private String name;
    private String gender;
    private String phone;
    private BigDecimal salary;
    private Integer deptId;
    // 关联属性（用于联表查询）
    private Dept dept;

}
