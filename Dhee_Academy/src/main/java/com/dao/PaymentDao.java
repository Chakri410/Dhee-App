package com.dao;

import java.util.List;
import com.dto.Payment;

public interface PaymentDao {

    boolean makePayment(Payment payment);

    List<Payment> getPaymentsByStudent(int studentId);

    Payment getPaymentById(int paymentId);

}