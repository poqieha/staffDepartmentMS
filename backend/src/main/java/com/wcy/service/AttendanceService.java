package com.wcy.service;

import com.wcy.pojo.Attendance;

import java.util.List;

public interface AttendanceService {
    boolean addAttendance(Attendance attendance);

    boolean deleteAttendance(Integer id);

    boolean updateAttendance(Attendance attendance);

    Attendance getAttendanceById(Integer id);

    List<Attendance> getAllAttendances();

    List<Attendance> searchAttendances(Integer empId, String status);
}