package com.wcy.service.impl;

import com.wcy.config.MyBatisUtil;
import com.wcy.mappers.AttendanceMapper;
import com.wcy.pojo.Attendance;
import com.wcy.service.AttendanceService;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class AttendanceServiceImpl implements AttendanceService {

    @Override
    public boolean addAttendance(Attendance attendance) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            int rows = mapper.insert(attendance);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteAttendance(Integer id) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            int rows = mapper.deleteById(id);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateAttendance(Attendance attendance) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            int rows = mapper.update(attendance);
            sqlSession.commit();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Attendance getAttendanceById(Integer id) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            return mapper.selectById(id);
        }
    }

    @Override
    public List<Attendance> getAllAttendances() {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            return mapper.selectAll();
        }
    }

    @Override
    public List<Attendance> searchAttendances(Integer empId, String status) {
        try (SqlSession sqlSession = MyBatisUtil.getSqlSession()) {
            AttendanceMapper mapper = sqlSession.getMapper(AttendanceMapper.class);
            return mapper.selectWithEmployee(empId, status);
        }
    }
}