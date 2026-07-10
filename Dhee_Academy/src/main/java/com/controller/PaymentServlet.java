package com.controller;

import java.io.IOException;
import java.sql.Timestamp;

import com.dao.PaymentDao;
import com.daoimplementation.PaymentDaoImpl;
import com.dto.Payment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Payment payment = new Payment();

        payment.setStudentId(Integer.parseInt(req.getParameter("studentId")));
        payment.setCourseId(Integer.parseInt(req.getParameter("courseId")));
        payment.setAmount(Double.parseDouble(req.getParameter("amount")));
        payment.setPaymentStatus("SUCCESS");
        payment.setPaymentDate(new Timestamp(System.currentTimeMillis()));

        PaymentDao dao = new PaymentDaoImpl();

        dao.makePayment(payment);

        resp.sendRedirect("success.jsp");
    }
}