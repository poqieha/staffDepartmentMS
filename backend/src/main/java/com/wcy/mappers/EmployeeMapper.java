package com.wcy.mappers;

import com.wcy.pojo.Employee;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface EmployeeMapper {
    /**
     * 插入新的员工信息
     * @param employee 员工对象
     * @return 影响的行数
     */
    int insert(Employee employee);

    /**
     * 根据ID删除员工
     * @param id 员工ID
     * @return 影响的行数
     */
    int deleteById(Integer id);

    /**
     * 更新员工信息
     * @param employee 员工对象
     * @return 影响的行数
     */
    int update(Employee employee);

    /**
     * 根据ID查询员工信息
     * @param id 员工ID
     * @return 员工对象
     */
    Employee selectById(Integer id);

    /**
     * 查询所有员工信息
     * @return 员工列表
     */
    List<Employee> selectAll();

    /**
     * 联表查询员工及其部门信息（一对一关系）
     * @param name 员工姓名（可选，用于模糊查询）
     * @param deptId 部门ID（可选）
     * @return 包含部门信息的员工列表
     */
    List<Employee> selectWithDept(@Param("name") String name, @Param("deptId") Integer deptId);

    /**
     * 动态SQL条件查询员工信息
     * @param name 员工姓名（可选，用于模糊查询）
     * @param deptId 部门ID（可选）
     * @param gender 性别（可选）
     * @return 员工列表
     */
    List<Employee> selectByCondition(@Param("name") String name, @Param("deptId") Integer deptId, @Param("gender") String gender);
}
