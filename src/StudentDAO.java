import java.sql.Connection;
import java.sql.PreparedStatement;
public class StudentDAO {

    public static void addStudent(Student s) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO student(id, name, email, password, gpa, major) " +
                            "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, s.getID());
            ps.setString(2, s.getName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPassword());
            ps.setFloat(5, s.getGPA());
            ps.setString(6, s.getMajor());

            ps.executeUpdate();

            System.out.println("Student added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

