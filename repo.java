import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Repository {

    private Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:students.db");
    }

    public void insertStudent(Student student) {
        String sql = "INSERT INTO students(id, firstName, age) VALUES(?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, student.getId());
            pstmt.setString(2, student.getFirstName());
            pstmt.setInt(3, student.getAge());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(Student.createStudent(
                        rs.getInt("id"),
                        rs.getString("firstName"),
                        rs.getInt("age")
                ));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return new ArrayList<>(students); // Defensive copy (extra safe)
    }
}