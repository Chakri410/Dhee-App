package com.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.dao.CourseDao;
import com.dto.Course;
import com.utility.DBConnection;

public class CourseDaoImpl implements CourseDao {

    private Connection con = DBConnection.getConnection();

    @Override
    public boolean addCourse(Course course) {

        String sql = "INSERT INTO courses(title, description, price, image_url, duration) VALUES(?,?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setDouble(3, course.getPrice());
            ps.setString(4, course.getImageUrl());
            ps.setString(5, course.getDuration());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Course> getAllCourses() {

        List<Course> courses = new ArrayList<>();

        String sql = "SELECT * FROM courses";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Course course = new Course();

                course.setCourseId(rs.getInt("course_id"));
                course.setTitle(rs.getString("title"));
                course.setDescription(rs.getString("description"));
                course.setPrice(rs.getDouble("price"));
                course.setImageUrl(rs.getString("image_url"));
                course.setDuration(rs.getString("duration"));

                courses.add(course);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return courses;
    }

    @Override
    public Course getCourseById(int id) {

        String sql = "SELECT * FROM courses WHERE course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Course course = new Course();

                course.setCourseId(rs.getInt("course_id"));
                course.setTitle(rs.getString("title"));
                course.setDescription(rs.getString("description"));
                course.setPrice(rs.getDouble("price"));
                course.setImageUrl(rs.getString("image_url"));
                course.setDuration(rs.getString("duration"));

                return course;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean updateCourse(Course course) {

        String sql = "UPDATE courses SET title=?, description=?, price=?, image_url=?, duration=? WHERE course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setDouble(3, course.getPrice());
            ps.setString(4, course.getImageUrl());
            ps.setString(5, course.getDuration());
            ps.setInt(6, course.getCourseId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteCourse(int id) {

        String sql = "DELETE FROM courses WHERE course_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}