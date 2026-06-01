package com.wcy.service.impl;

import com.wcy.config.MyBatisUtil;
import com.wcy.mappers.AttendanceMapper;
import com.wcy.mappers.EmployeeMapper;
import com.wcy.pojo.Employee;
import com.wcy.service.EmployeeService;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    @Override
    public boolean addEmployee(Employee employee) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            EmployeeMapper empMapper = sqlSession.getMapper(EmployeeMapper.class);
            // 关联部门通过 deptId 已经在前端传入
            int rows = empMapper.insert(employee);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteEmployee(Integer id) {
        SqlSession sqlSession = null;
        try {
            sqlSession = MyBatisUtil.getSqlSession();
            AttendanceMapper attMapper = sqlSession.getMapper(AttendanceMapper.class);
            EmployeeMapper empMapper = sqlSession.getMapper(EmployeeMapper.class);
            // 先删除考勤记录
            attMapper.deleteByEmpId(id);
            // 再删除员工
            int rows = empMapper.deleteById(id);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            if (sqlSession != null) sqlSession.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (sqlSession != null) sqlSession.close();
        }
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
            int rows = mapper.update(employee);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<Employee> getAllEmployees() {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
            // 使用selectWithDept方法获取包含部门信息的员工数据
            return mapper.selectWithDept(null, null);
        }
    }

    @Override
    public List<Employee> searchEmployees(String name, Integer deptId, String gender) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            EmployeeMapper mapper = sqlSession.getMapper(EmployeeMapper.class);
            // 使用selectWithDept方法获取包含部门信息的员工数据
            List<Employee> employees = mapper.selectWithDept(name, deptId);
            // 如果有性别条件，需要过滤结果
            if (gender != null && !gender.isEmpty()) {
                return employees.stream()
                        .filter(emp -> gender.equals(emp.getGender()))
                        .toList();
            }
            return employees;
        }
    }
}