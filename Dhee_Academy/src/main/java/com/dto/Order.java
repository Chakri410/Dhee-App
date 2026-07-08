package com.dto;

import java.sql.Timestamp;

public class Order {

    private int purchaseId;
    private int studentId;
    private int courseId;
    private int paymentId;
    private Timestamp purchaseDate;

    public Order() {
    }

    public Order(int purchaseId, int studentId, int courseId,
                 int paymentId, Timestamp purchaseDate) {
        this.purchaseId = purchaseId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.paymentId = paymentId;
        this.purchaseDate = purchaseDate;
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public Timestamp getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Timestamp purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
}