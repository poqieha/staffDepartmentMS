package com.wcy.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wcy.pojo.Dept;
import com.wcy.service.DeptService;
import com.wcy.service.impl.DeptServiceImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/dept/*")
public class DeptServlet extends HttpServlet {
    private DeptService deptService = new DeptServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String method = req.getMethod();
        String pathInfo = req.getPathInfo();
        resp.setContentType("application/json;charset=UTF-8");

        try {
            if ("GET".equals(method) && (pathInfo == null || "/".equals(pathInfo))) {
                resp.getWriter().write(objectMapper.writeValueAsString(deptService.getAllDepts()));
            } else if ("GET".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                Integer id = Integer.parseInt(pathInfo.substring(1));
                resp.getWriter().write(objectMapper.writeValueAsString(deptService.getDeptById(id)));
            } else if ("POST".equals(method)) {
                Dept dept = parseRequestBody(req);
                boolean success = deptService.addDept(dept);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("PUT".equals(method)) {
                Dept dept = parseRequestBody(req);
                boolean success = deptService.updateDept(dept);
                Map<String, Object> result = new HashMap<>();
                result.put("success", success);
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else if ("DELETE".equals(method) && pathInfo != null && pathInfo.matches("/\\d+")) {
                Integer id = Integer.parseInt(pathInfo.substring(1));
                boolean success = deptService.deleteDept(id);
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

    private Dept parseRequestBody(HttpServletRequest req) throws IOException {
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) sb.append(line);
        return objectMapper.readValue(sb.toString(), Dept.class);
    }
}
