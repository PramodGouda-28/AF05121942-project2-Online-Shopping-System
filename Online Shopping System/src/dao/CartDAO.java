package dao;

import java.sql.*;
import db.DBConnection;

public class CartDAO {

    public void addToCart(int userId, int productId, int qty) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO cart(user_id, product_id, quantity) VALUES (?, ?, ?)");
        ps.setInt(1, userId);
        ps.setInt(2, productId);
        ps.setInt(3, qty);

        ps.executeUpdate();
        System.out.println("Added to cart!");
        con.close();
    }

    public void viewCart(int userId) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM cart WHERE user_id=?");
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println("Product: " + rs.getInt("product_id") +
                    " Qty: " + rs.getInt("quantity"));
        }
        con.close();
    }

    public void clearCart(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM cart WHERE user_id=?");
        ps.setInt(1, userId);
        ps.executeUpdate();
        con.close();
    }
}

