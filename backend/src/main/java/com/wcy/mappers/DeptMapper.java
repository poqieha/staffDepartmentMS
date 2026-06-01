package com.wcy.mappers;

import com.wcy.pojo.Dept;
import java.util.List;

public interface DeptMapper {
    /**
     * 插入新的部门信息
     * @param dept 部门对象
     * @return 影响的行数
     */
    int insert(Dept dept);

    /**
     * 根据ID删除部门
     * @param id 部门ID
     * @return 影响的行数
     */
    int deleteById(Integer id);

    /**
     * 更新部门信息
     * @param dept 部门对象
     * @return 影响的行数
     */
    int update(Dept dept);

    /**
     * 根据ID查询部门信息
     * @param id 部门ID
     * @return 部门对象
     */
    Dept selectById(Integer id);

    /**
     * 查询所有部门信息
     * @return 部门列表
     */
    List<Dept> selectAll();

    /**
     * 一对多查询：根据部门ID查询部门及其所有员工信息
     * @param id 部门ID
     * @return 包含员工列表的部门对象
     */
    Dept selectDeptWithEmployees(Integer id);
}