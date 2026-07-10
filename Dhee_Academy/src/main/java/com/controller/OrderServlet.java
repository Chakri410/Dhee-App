package com.controller;

import java.io.IOException;
import java.sql.Timestamp;

import com.dao.OrderDao;
import com.daoimplementation.OrderDaoImpl;
import com.dto.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/purchase")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Order order = new Order();

        order.setStudentId(Integer.parseInt(req.getParameter("studentId")));
        order.setCourseId(Integer.parseInt(req.getParameter("courseId")));
        order.setPaymentId(Integer.parseInt(req.getParameter("paymentId")));
        order.setPurchaseDate(new Timestamp(System.currentTimeMillis()));

        OrderDao dao = new OrderDaoImpl();

        dao.purchaseCourse(order);

        resp.sendRedirect("mycourses.jsp");
    }
}