package com.wcy.mappers;

import com.wcy.pojo.Attendance;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AttendanceMapper {
    /**
     * 插入新的考勤记录
     * @param attendance 考勤对象
     * @return 影响的行数
     */
    int insert(Attendance attendance);

    /**
     * 根据ID删除考勤记录
     * @param id 考勤记录ID
     * @return 影响的行数
     */
    int deleteById(Integer id);

    /**
     * 更新考勤记录信息
     * @param attendance 考勤对象
     * @return 影响的行数
     */
    int update(Attendance attendance);

    /**
     * 根据ID查询考勤记录
     * @param id 考勤记录ID
     * @return 考勤对象
     */
    Attendance selectById(Integer id);

    /**
     * 查询所有考勤记录
     * @return 考勤记录列表
     */
    List<Attendance> selectAll();

    /**
     * 根据员工ID删除考勤记录（用于级联删除）
     * @param empId 员工ID
     * @return 影响的行数
     */
    int deleteByEmpId(Integer empId);

    /**
     * 条件查询考勤记录（联表查询员工姓名）
     * @param empId 员工ID（可选）
     * @param status 考勤状态（可选）
     * @return 考勤记录列表
     */
    List<Attendance> selectWithEmployee(@Param("empId") Integer empId, @Param("status") String status);
}