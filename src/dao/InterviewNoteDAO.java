package dao;

import database.DatabaseConnection;
import model.InterviewNote;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InterviewNoteDAO {

    // Add Note
    public boolean addInterviewNote(InterviewNote note) {

        String query = "INSERT INTO InterviewNotes(application_id,question,answer,feedback) VALUES(?,?,?,?)";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, note.getApplicationId());
            ps.setString(2, note.getQuestion());
            ps.setString(3, note.getAnswer());
            ps.setString(4, note.getFeedback());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // View Notes
    public List<InterviewNote> getNotes(int applicationId) {

        List<InterviewNote> notes = new ArrayList<>();

        String query = "SELECT * FROM InterviewNotes WHERE application_id=?";

        try (
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, applicationId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                InterviewNote note = new InterviewNote();
                note.setNoteId(rs.getInt("note_id"));
                note.setApplicationId(rs.getInt("application_id"));
                note.setQuestion(rs.getString("question"));
                note.setAnswer(rs.getString("answer"));
                note.setFeedback(rs.getString("feedback"));
                notes.add(note);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return notes;
    }
}