package dao;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import DBConnection.DBConnection;

public class StudentDAO {

    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (id, name, email, phone) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.createConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, student.getId());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getPhone());
            stmt.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection connection = DBConnection.createConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                rs.getInt("id");
                rs.getString("name");
                rs.getString("email");
                students.add(new Student());
            }
        }
        return students;
    }

	public boolean studentExists(int id) {
		    String sql = "SELECT COUNT(*) FROM students WHERE id = ?";
		    try (Connection conn = DBConnection.createConnection();
		         PreparedStatement stmt = conn.prepareStatement(sql)) {

		        stmt.setInt(1, id);
		        ResultSet rs = stmt.executeQuery();
		        if (rs.next()) {
		            return rs.getInt(1) > 0;
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return false;
		// TODO Auto-generated method stub
		
	}

    // Implement other methods (search, update, delete) similarly.
}
