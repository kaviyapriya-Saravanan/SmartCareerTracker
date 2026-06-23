import dao.ApplicationDAO;
import dao.InterviewNoteDAO;
import dao.UserDAO;
import model.Application;
import model.InterviewNote;
import model.User;
import service.ReportService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static UserDAO userDAO = new UserDAO();
    private static ApplicationDAO applicationDAO = new ApplicationDAO();
    private static InterviewNoteDAO noteDAO = new InterviewNoteDAO();
    private static ReportService reportService = new ReportService();
    private static User loggedInUser = null;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=================================");
            System.out.println(" SMART CAREER TRACKER ");
            System.out.println("=================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: registerUser(); break;
                case 2: loginUser(); break;
                case 3: System.out.println("Thank You!"); System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }

    private static void registerUser() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();

            if (userDAO.emailExists(email)) {
                System.out.println("Email already exists.");
                return;
            }

            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (password.length() < 6) {
                System.out.println("Password must be at least 6 characters.");
                return;
            }

            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);

            if (userDAO.registerUser(user)) {
                System.out.println("Registration Successful!");
            } else {
                System.out.println("Registration Failed!");
            }
        } catch (Exception e) {
            System.out.println("Invalid Input.");
        }
    }

    private static void loginUser() {
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = userDAO.loginUser(email, password);

        if (user != null) {
            loggedInUser = user;
            System.out.println("\nWelcome " + user.getName());
            userMenu();
        } else {
            System.out.println("Invalid Credentials");
        }
    }

    private static void userMenu() {
        while (loggedInUser != null) {
            System.out.println("\n========== USER MENU ==========");
            System.out.println("1. Add Application");
            System.out.println("2. View Applications");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Application");
            System.out.println("5. Search Company");
            System.out.println("6. Dashboard");
            System.out.println("7. Add Interview Note");
            System.out.println("8. View Interview Notes");
            System.out.println("9. Export CSV");
            System.out.println("10. Logout");
            System.out.print("Choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: addApplication(); break;
                case 2: viewApplications(); break;
                case 3: updateStatus(); break;
                case 4: deleteApplication(); break;
                case 5: searchCompany(); break;
                case 6: dashboard(); break;
                case 7: addInterviewNote(); break;
                case 8: viewInterviewNotes(); break;
                case 9: exportCSV(); break;
                case 10: logout(); break;
                default: System.out.println("Invalid Choice");
            }
        }
    }

    private static void addApplication() {
        try {
            Application app = new Application();
            System.out.print("Company Name: ");
            app.setCompanyName(scanner.nextLine());
            System.out.print("Role: ");
            app.setRole(scanner.nextLine());
            System.out.print("Date (yyyy-MM-dd): ");
            app.setApplicationDate(scanner.nextLine());
            app.setStatus("Applied");
            System.out.print("Notes: ");
            app.setNotes(scanner.nextLine());
            app.setUserId(loggedInUser.getUserId());

            if (applicationDAO.addApplication(app)) {
                System.out.println("Application Added Successfully!");
            } else {
                System.out.println("Failed.");
            }
        } catch (Exception e) {
            System.out.println("Invalid Input.");
        }
    }

    private static void viewApplications() {
        List<Application> list = applicationDAO.getApplications(loggedInUser.getUserId());

        if (list.isEmpty()) {
            System.out.println("No Applications Found.");
            return;
        }

        for (Application app : list) {
            System.out.println("\nID: " + app.getApplicationId());
            System.out.println("Company: " + app.getCompanyName());
            System.out.println("Role: " + app.getRole());
            System.out.println("Status: " + app.getStatus());
            System.out.println("Date: " + app.getApplicationDate());
        }
    }

    private static void updateStatus() {
        System.out.print("Application ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("\nStatuses: Applied | Assessment | Technical Interview | HR Interview | Selected | Rejected");
        System.out.print("Enter Status: ");
        String status = scanner.nextLine();

        if (applicationDAO.updateApplicationStatus(id, status)) {
            System.out.println("Updated Successfully.");
        } else {
            System.out.println("Update Failed.");
        }
    }

    private static void deleteApplication() {
        System.out.print("Application ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (applicationDAO.deleteApplication(id)) {
            System.out.println("Deleted Successfully.");
        } else {
            System.out.println("Delete Failed.");
        }
    }

    private static void searchCompany() {
        System.out.print("Company Name: ");
        String company = scanner.nextLine();
        List<Application> list = applicationDAO.searchByCompany(company);

        for (Application app : list) {
            System.out.println(app.getApplicationId() + " | " + app.getCompanyName() + " | " + app.getStatus());
        }
    }

    private static void dashboard() {
        List<Application> apps = applicationDAO.getApplications(loggedInUser.getUserId());

        int total = apps.size();
        int selected = 0, rejected = 0, interviews = 0;

        for (Application app : apps) {
            String status = app.getStatus();
            if (status.equalsIgnoreCase("Selected")) selected++;
            if (status.equalsIgnoreCase("Rejected")) rejected++;
            if (status.equalsIgnoreCase("Assessment") ||
                status.equalsIgnoreCase("Technical Interview") ||
                status.equalsIgnoreCase("HR Interview")) interviews++;
        }

        double percentage = total > 0 ? ((double) selected / total) * 100 : 0;

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("Total Applications : " + total);
        System.out.println("Total Interviews   : " + interviews);
        System.out.println("Selected           : " + selected);
        System.out.println("Rejected           : " + rejected);
        System.out.println("Selection %        : " + percentage);
    }

    private static void addInterviewNote() {
        InterviewNote note = new InterviewNote();
        System.out.print("Application ID: ");
        note.setApplicationId(Integer.parseInt(scanner.nextLine()));
        System.out.print("Question: ");
        note.setQuestion(scanner.nextLine());
        System.out.print("Answer: ");
        note.setAnswer(scanner.nextLine());
        System.out.print("Feedback: ");
        note.setFeedback(scanner.nextLine());

        if (noteDAO.addInterviewNote(note)) {
            System.out.println("Note Saved.");
        } else {
            System.out.println("Failed.");
        }
    }

    private static void viewInterviewNotes() {
        System.out.print("Application ID: ");
        int appId = Integer.parseInt(scanner.nextLine());
        List<InterviewNote> notes = noteDAO.getNotes(appId);

        for (InterviewNote note : notes) {
            System.out.println("\nQuestion: " + note.getQuestion());
            System.out.println("Answer: " + note.getAnswer());
            System.out.println("Feedback: " + note.getFeedback());
        }
    }

    private static void exportCSV() {
        List<Application> list = applicationDAO.getApplications(loggedInUser.getUserId());
        reportService.exportApplicationsToCSV(list, "applications_report.csv");
    }

    private static void logout() {
        loggedInUser = null;
        System.out.println("Logged Out Successfully.");
    }
}