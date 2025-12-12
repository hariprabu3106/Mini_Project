package Driver;

import java.sql.*;

public class JDBD_1 {

    public static void main(String[] args) throws SQLException {
        try {
         
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            System.out.println(e.toString());
        }

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/sit", "root", "");

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM sit");

        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + "\t" + rs.getInt(3) + "\t" + rs.getString(2) );
        }

        con.close();
    }
}