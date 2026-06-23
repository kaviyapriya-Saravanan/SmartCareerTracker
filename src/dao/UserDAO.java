package dao;

import database.DatabaseConnection;
import model.User;

import java.sql.*;

public class UserDAO {

    // Register User
    public boolean registerUser(User user) {

        String query = "INSERT INTO Users(name,email,password) VALUES(?,?,?)";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Registration Failed!");
            e.printStackTrace();
        }
        return false;
    }

    // Login User
    public User loginUser(String email, String password) {

        String query = "SELECT * FROM Users WHERE email=? AND password=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Check Email Exists
    public boolean emailExists(String email) {

        String query = "SELECT * FROM Users WHERE email=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}