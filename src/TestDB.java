import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded!");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school_timetable",
                    "root",
                    "fahad@2705");

            System.out.println("Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
