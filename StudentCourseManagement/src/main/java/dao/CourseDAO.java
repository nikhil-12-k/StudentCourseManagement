package dao;

import model.Course;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // Method to add course
    public void addCourse(Course course) throws SQLException {
        String sql = "INSERT INTO courses (id, name, fee, duration) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.createConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, course.getId());
            stmt.setString(2, course.getName());  // Make sure name is correctly passed
            stmt.setDouble(3, course.getFee());
            stmt.setString(4, course.getDuration());

            stmt.executeUpdate();
        }
    }

    // Method to retrieve all courses
    public List<Course> getAllCourses() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection connection = DBConnection.createConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double fee = rs.getDouble("fee");
                String duration = rs.getString("duration");
                courses.add(new Course(id, name, fee, duration));
            }
        }
        return courses;
    }
}
