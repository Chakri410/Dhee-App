package com.controller;

import java.io.IOException;

import com.dao.CourseDao;
import com.daoimplementation.CourseDaoImpl;
import com.dto.Course;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addCourse")
public class CourseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Course course = new Course();

        course.setTitle(req.getParameter("title"));
        course.setDescription(req.getParameter("description"));
        course.setPrice(Double.parseDouble(req.getParameter("price")));
        course.setImageUrl(req.getParameter("image"));
        course.setDuration(req.getParameter("duration"));

        CourseDao dao = new CourseDaoImpl();

        if (dao.addCourse(course)) {
            resp.sendRedirect("admin.jsp");
        } else {
            resp.sendRedirect("addCourse.jsp");
        }
    }
}