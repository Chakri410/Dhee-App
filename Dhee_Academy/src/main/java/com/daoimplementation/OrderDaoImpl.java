package com.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.dao.OrderDao;
import com.dto.Order;
import com.utility.DBConnection;

public class OrderDaoImpl implements OrderDao {

    private Connection con = DBConnection.getConnection();

    @Override
    public boolean purchaseCourse(Order order) {

        String sql = "INSERT INTO purchases(student_id, course_id, payment_id, purchase_date) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, order.getStudentId());
            ps.setInt(2, order.getCourseId());
            ps.setInt(3, order.getPaymentId());
            ps.setTimestamp(4, order.getPurchaseDate());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Order> getOrdersByStudent(int studentId) {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM purchases WHERE student_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setPurchaseId(rs.getInt("purchase_id"));
                order.setStudentId(rs.getInt("student_id"));
                order.setCourseId(rs.getInt("course_id"));
                order.setPaymentId(rs.getInt("payment_id"));
                order.setPurchaseDate(rs.getTimestamp("purchase_date"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

}