import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/project";
        String user = "root";
        String password = "Tamizh@2005";  // change if needed

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

            // Insert record
            String insert = "INSERT INTO project ( id,name, marks) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insert);
            ps.setInt(1, 101);
            ps.setString(2, "Arun");
            ps.setInt(3, 85);
            ps.executeUpdate();
            System.out.println("Record Inserted");

            // Fetch records
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM project");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("marks")
                );
            }

            // Close
            rs.close();
            stmt.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
