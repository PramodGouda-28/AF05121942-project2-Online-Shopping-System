package dao;

import java.sql.*;
import db.DBConnection;

public class UserDAO {

    public void register(String u, String p) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(username, password) VALUES (?, ?)");
        ps.setString(1, u);
        ps.setString(2, p);
        ps.executeUpdate();
        System.out.println("User Registered!");
        con.close();
    }

    public int login(String u, String p) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?");
        ps.setString(1, u);
        ps.setString(2, p);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) return rs.getInt("user_id");
        return -1;
    }
}
