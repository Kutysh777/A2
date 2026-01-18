import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TeacherDAO {

    public static void addTeacher(Teacher t) {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO teacher(id, name, email, password, Teaching_disciplines) " +
                            "VALUES(?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, t.getID());
            ps.setString(2, t.getName());
            ps.setString(3, t.getEmail());
            ps.setString(4, t.getPassword());
            ps.setString(5, t.getTeaching_disciplines());

            ps.executeUpdate();

            System.out.println("Teacher added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Teacher> getAllTeachers() {

        ArrayList<Teacher> list = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM teacher";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Teacher t = new Teacher(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("Teaching_disciplines")
                );

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }
    public static void updateTeacher(Teacher t) {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE teacher SET name=?, email=?, password=?, Teaching_disciplines=? " +
                            "WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, t.getName());
            ps.setString(2, t.getEmail());
            ps.setString(3, t.getPassword());
            ps.setString(4, t.getTeaching_disciplines());
            ps.setInt(5, t.getID());

            ps.executeUpdate();

            System.out.println("Teacher updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void deleteTeacher(int id) {
        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "DELETE FROM teacher WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Teacher deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
