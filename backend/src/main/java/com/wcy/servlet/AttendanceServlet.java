package com.wcy.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.wcy.pojo.Attendance;
import com.wcy.service.AttendanceService;
import com.wcy.service.impl.AttendanceServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/attendance/*")
public class AttendanceServlet extends HttpServlet {
    private AttendanceService attendanceService = new AttendanceServiceImpl();
    private ObjectMapper objectMapper;

    @Override
    public void init() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String method = req.getMethod();
        String pathInfo = req.getPathInfo();
        resp.setContentType("application/json;charset=UTF-8");

        try {
            if ("GET".equals(method) && (pathInfo == null || "/".equals(pathInfo))) {
                // 带条件查询
                String empIdParam = req.getParameter("empId");
                Integer empId = (empIdParam != null && !empIdParam.isEmpty()) ? Integer.parseInt(empIdParam) : null;
                String status = req.getParameter("status");
                resp.getWriter().write(objectMapper.writeValueAsString(attendanceService.searchAttendances(empId, status)));
            } else if ("GET".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                Integer id = Integer.parseInt(pathInfo.substring(1));
                resp.getWriter().write(objectMapper.writeValueAsString(attendanceService.getAttendanceById(id)));
            } else if ("POST".equals(method)) {
                Attendance att = parseRequestBody(req);
                boolean success = attendanceService.addAttendance(att);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("PUT".equals(method)) {
                Attendance att = parseRequestBody(req);
                boolean success = attendanceService.updateAttendance(att);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("DELETE".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                Integer id = Integer.parseInt(pathInfo.substring(1));
                boolean success = attendanceService.deleteAttendance(id);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private Attendance parseRequestBody(HttpServletRequest req) throws IOException {
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);
        return objectMapper.readValue(sb.toString(), Attendance.class);
    }
}