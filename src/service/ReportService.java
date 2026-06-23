package service;

import model.Application;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportService {

    public void exportApplicationsToCSV(
            List<Application> applications,
            String fileName) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(fileName))) {

            writer.write(
                "Application ID,Company,Role,Date,Status,Notes,User ID"
            );
            writer.newLine();

            for (Application app : applications) {
                writer.write(
                    app.getApplicationId() + "," +
                    app.getCompanyName() + "," +
                    app.getRole() + "," +
                    app.getApplicationDate() + "," +
                    app.getStatus() + "," +
                    app.getNotes() + "," +
                    app.getUserId()
                );
                writer.newLine();
            }

            System.out.println("\nCSV Report Generated Successfully!");

        } catch (IOException e) {
            System.out.println("Error while generating report.");
            e.printStackTrace();
        }
    }
}