package dao;
import java.sql.*;
import db.DBConnection;

public class ProductDAO {

    public void addProduct(String name, String cat, double price, int stock) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO products(name, category, price, stock) VALUES (?, ?, ?, ?)");
        ps.setString(1, name);
        ps.setString(2, cat);
        ps.setDouble(3, price);
        ps.setInt(4, stock);
        ps.executeUpdate();
        System.out.println("Product Added!");
        con.close();
    }

    public void viewProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | Price: " +
                    rs.getDouble(4) + " | Stock: " +
                    rs.getInt(5));
        }
        con.close();
    }

    public void searchProduct(String name) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM products WHERE name LIKE ?");
        ps.setString(1, "%" + name + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " + rs.getString(2));
        }
        con.close();
    }
}
