package com.wcy.service;

import com.wcy.pojo.Dept;

import java.util.List;

public interface DeptService {
    boolean addDept(Dept dept);
    boolean deleteDept(Integer id);
    boolean updateDept(Dept dept);
    Dept getDeptById(Integer id);
    List<Dept> getAllDepts();
}