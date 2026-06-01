package com.wcy.service.impl;

import com.wcy.config.MyBatisUtil;
import com.wcy.mappers.DeptMapper;
import com.wcy.pojo.Dept;
import com.wcy.service.DeptService;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class DeptServiceImpl implements DeptService {

    @Override
    public boolean addDept(Dept dept) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
            int rows = mapper.insert(dept);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteDept(Integer id) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
            int rows = mapper.deleteById(id);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateDept(Dept dept) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
            int rows = mapper.update(dept);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Dept getDeptById(Integer id) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<Dept> getAllDepts() {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
            return mapper.selectAll();
        }
    }
}