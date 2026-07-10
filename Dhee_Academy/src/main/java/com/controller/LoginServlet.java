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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        StudenntDao dao = new StudentDaoImpl();

        Student student = dao.login(email, password);

        if (student != null) {

            HttpSession session = req.getSession();
            session.setAttribute("student", student);

            resp.sendRedirect("dashboard.jsp");

        } else {

            resp.sendRedirect("login.jsp");

        }
    }
}