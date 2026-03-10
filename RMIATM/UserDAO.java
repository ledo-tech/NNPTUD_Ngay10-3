package RMIATM;

import models.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public boolean addUser(User u) {
        String sql = "INSERT INTO Users (id, name, password, balance, interest) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = SQLServer_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getId());
            ps.setString(2, u.getName());
            ps.setString(3, u.getPassword());
            ps.setDouble(4, u.getBalance());
            ps.setDouble(5, u.getInterest());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User findUser(String name, String password) {
        String sql = "SELECT * FROM Users WHERE name=? AND password=?";
        try (Connection con = SQLServer_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getString("name"),
                    rs.getString("id"),
                    rs.getString("password"),
                    rs.getDouble("balance"),
                    rs.getDouble("interest")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateBalance(String id, double newBalance) {
        String sql = "UPDATE Users SET balance=? WHERE id=?";
        try (Connection con = SQLServer_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setString(2, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
