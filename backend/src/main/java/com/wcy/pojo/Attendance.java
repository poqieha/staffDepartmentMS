package com.wcy.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Attendance {
    private Integer id;
    private Integer empId;
    private LocalDate attendanceDate;
    private String status;
    private String remark;
    // 关联员工姓名 (用于联表展示)
    private String employeeName;
}
