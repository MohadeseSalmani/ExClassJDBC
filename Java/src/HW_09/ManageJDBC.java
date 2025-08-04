package HW_09;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ManageJDBC {
static void AddStudent(Student student) throws SQLException {
    String insertSQL = "INSERT INTO student (id, name, major, year, gpa) VALUES (?, ?, ?, ?, ?)";

    PreparedStatement preparedStatement = JDBCConnection.getConnection().prepareStatement(insertSQL);
    preparedStatement.setInt(1, student.getId());
    preparedStatement.setString(2, student.getName());
    preparedStatement.setString(3, student.getMajor());
    preparedStatement.setInt(4, student.getYear());
    preparedStatement.setDouble(5, student.getGpa());

    preparedStatement.executeUpdate();
        }
}
