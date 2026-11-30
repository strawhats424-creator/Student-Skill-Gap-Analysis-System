
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/uu";
        String username = "root";
        String password = "YOUR_MYSQL_PASSWORD";

        try {
            Class.forName("com.mysql.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT student_id, student_name FROM btech_cse LIMIT 10"
            );

            System.out.println("STUDENT RECORDS");
            System.out.println("------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " - " +
                                rs.getString("student_name")
                );
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
