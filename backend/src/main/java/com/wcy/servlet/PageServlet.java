package com.wcy.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wcy.pojo.Employee;
import com.wcy.service.EmployeeService;
import com.wcy.service.impl.EmployeeServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/api/page/employee")
public class PageServlet extends HttpServlet {
    private EmployeeService employeeService = new EmployeeServiceImpl();
    private ObjectMapper objectMapper;

    @Override
    public void init() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        try {
            int pageNum = Integer.parseInt(req.getParameter("pageNum") == null ? "1" : req.getParameter("pageNum"));
            int pageSize = Integer.parseInt(req.getParameter("pageSize") == null ? "5" : req.getParameter("pageSize"));
            String name = req.getParameter("name");
            String deptIdParam = req.getParameter("deptId");
            Integer deptId = (deptIdParam != null && !deptIdParam.isEmpty()) ? Integer.parseInt(deptIdParam) : null;
            String gender = req.getParameter("gender");

            PageHelper.startPage(pageNum, pageSize);
            List<Employee> list = employeeService.searchEmployees(name, deptId, gender);
            PageInfo<Employee> pageInfo = new PageInfo<>(list);

            Map<String, Object> result = new HashMap<>();
            result.put("total", pageInfo.getTotal());
            result.put("rows", pageInfo.getList());
            objectMapper.writeValue(resp.getWriter(), result);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            objectMapper.writeValue(resp.getWriter(), error);
        }
    }
}
