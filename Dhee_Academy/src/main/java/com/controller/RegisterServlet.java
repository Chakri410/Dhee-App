package com.controller;

import java.io.IOException;

import com.dao.StudenntDao;
import com.daoimplementation.StudentDaoImpl;
import com.dto.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPassword(password);

        StudenntDao dao = new StudentDaoImpl();

        if (dao.registerStudent(student)) {
            resp.sendRedirect("login.jsp");
        } else {
            resp.sendRedirect("register.jsp");
        }
    }
}