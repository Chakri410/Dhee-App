package com.dao;

import java.util.List;
import com.dto.Order;

public interface OrderDao {

    boolean purchaseCourse(Order order);

    List<Order> getOrdersByStudent(int studentId);

}