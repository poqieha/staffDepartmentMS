package com.wcy.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dept {
    private Integer id;
    private String name;
    private String description;
    // 一对多: 部门下的员工列表 (用于collection)
    private List<Employee> employees;
}
