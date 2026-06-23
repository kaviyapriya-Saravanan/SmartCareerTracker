package dao;

import database.DatabaseConnection;
import model.Application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    // Add Application
    public boolean addApplication(Application application) {

        String query = "INSERT INTO Applications(company_name,role,application_date,status,notes,user_id) VALUES(?,?,?,?,?,?)";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, application.getCompanyName());
            ps.setString(2, application.getRole());
            ps.setString(3, application.getApplicationDate());
            ps.setString(4, application.getStatus());
            ps.setString(5, application.getNotes());
            ps.setInt(6, application.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // View All Applications
    public List<Application> getApplications(int userId) {

        List<Application> applications = new ArrayList<>();

        String query = "SELECT * FROM Applications WHERE user_id=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setCompanyName(rs.getString("company_name"));
                app.setRole(rs.getString("role"));
                app.setApplicationDate(rs.getString("application_date"));
                app.setStatus(rs.getString("status"));
                app.setNotes(rs.getString("notes"));
                app.setUserId(rs.getInt("user_id"));
                applications.add(app);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }

    // Update Status
    public boolean updateApplicationStatus(int applicationId, String status) {

        String query = "UPDATE Applications SET status=? WHERE application_id=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Delete Application
    public boolean deleteApplication(int applicationId) {

        String query = "DELETE FROM Applications WHERE application_id=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, applicationId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Search By Company Name
    public List<Application> searchByCompany(String companyName) {

        List<Application> applications = new ArrayList<>();

        String query = "SELECT * FROM Applications WHERE company_name LIKE ?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, "%" + companyName + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("application_id"));
                app.setCompanyName(rs.getString("company_name"));
                app.setRole(rs.getString("role"));
                app.setApplicationDate(rs.getString("application_date"));
                app.setStatus(rs.getString("status"));
                app.setNotes(rs.getString("notes"));
                app.setUserId(rs.getInt("user_id"));
                applications.add(app);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return applications;
    }
}