package com.wcy.service;

import com.wcy.pojo.Employee;

import java.util.List;

public interface EmployeeService {
    boolean addEmployee(Employee employee);

    boolean deleteEmployee(Integer id);

    boolean updateEmployee(Employee employee);

    Employee getEmployeeById(Integer id);

    List<Employee> getAllEmployees();

    List<Employee> searchEmployees(String name, Integer deptId, String gender);
}
