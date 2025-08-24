package fakeNewsDetection.model;

import java.sql.*;

public class DBManager {
    private static final String URL = "jdbc:mysql://localhost:3306/fakenews";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void logResult(String headline, boolean isFake) {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO history (headline, is_fake) VALUES (?, ?)");
            ps.setString(1, headline);
            ps.setBoolean(2, isFake);
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
