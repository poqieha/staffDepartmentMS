package com.wcy.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.wcy.pojo.Employee;
import com.wcy.service.EmployeeService;
import com.wcy.service.impl.EmployeeServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/employee/*")
public class EmployeeServlet extends HttpServlet {
    private EmployeeService employeeService = new EmployeeServiceImpl();
    private ObjectMapper objectMapper;

    @Override
    public void init() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getMethod();
        String pathInfo = req.getPathInfo();
        resp.setContentType("application/json;charset=UTF-8");

        try {
            if ("GET".equals(method) && (pathInfo == null || "/".equals(pathInfo))) {
                // 查询所有
                resp.getWriter().write(objectMapper.writeValueAsString(employeeService.getAllEmployees()));
            } else if ("GET".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                // 根据ID查询
                Integer id = Integer.parseInt(pathInfo.substring(1));
                resp.getWriter().write(objectMapper.writeValueAsString(employeeService.getEmployeeById(id)));
            } else if ("POST".equals(method)) {
                // 新增
                Employee emp = parseRequestBody(req);
                boolean success = employeeService.addEmployee(emp);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("PUT".equals(method)) {
                // 修改
                Employee emp = parseRequestBody(req);
                boolean success = employeeService.updateEmployee(emp);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("DELETE".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                Integer id = Integer.parseInt(pathInfo.substring(1));
                boolean success = employeeService.deleteEmployee(id);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            resp.getWriter().write(objectMapper.writeValueAsString(error));
        }
    }

    private Employee parseRequestBody(HttpServletRequest req) throws IOException {
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);
        return objectMapper.readValue(sb.toString(), Employee.class);
    }
}