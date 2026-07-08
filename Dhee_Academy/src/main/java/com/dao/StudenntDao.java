package com.dao;

import java.util.List;
import com.dto.Student;

public interface StudenntDao {

    boolean registerStudent(Student student);

    Student login(String email, String password);

    Student getStudentById(int studentId);

    List<Student> getAllStudents();

    boolean updateStudent(Student student);

    boolean deleteStudent(int studentId);

}