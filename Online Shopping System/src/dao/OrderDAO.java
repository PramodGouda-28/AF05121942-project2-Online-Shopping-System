package dao;

import java.sql.*;
import db.DBConnection;

public class OrderDAO {

    public void placeOrder(int userId) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "SELECT p.price, c.quantity FROM cart c JOIN products p ON c.product_id=p.product_id WHERE c.user_id=?");
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();
        double total = 0;

        while (rs.next()) {
            total += rs.getDouble("price") * rs.getInt("quantity");
        }

        PreparedStatement insert = con.prepareStatement(
                "INSERT INTO orders(user_id, total_amount) VALUES (?, ?)");
        insert.setInt(1, userId);
        insert.setDouble(2, total);
        insert.executeUpdate();

        new CartDAO().clearCart(userId);

        System.out.println("Order placed! Total: " + total);
        con.close();
    }
}
