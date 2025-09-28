package dao;

import model.Enrollment;


import java.sql.*;

import DBConnection.DBConnection;

public class EnrollmentDAO {

    public void enrollStudent(Enrollment enrollment) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (Connection connection = DBConnection.createConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, enrollment.getStudentId());
            stmt.setInt(2, enrollment.getCourseId());

            stmt.executeUpdate();
        }
    }

    // Other methods like view enrollments, cancel enrollment can be implemented here.
}
