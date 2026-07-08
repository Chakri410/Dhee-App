package com.dao;

import java.util.List;
import com.dto.Course;

public interface CourseDao {

    boolean addCourse(Course course);

    List<Course> getAllCourses();

    Course getCourseById(int id);

    boolean updateCourse(Course course);

    boolean deleteCourse(int id);

}