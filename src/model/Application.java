package model;

public class Application {
    private int applicationId;
    private String companyName;
    private String role;
    private String applicationDate;
    private String status;
    private String notes;
    private int userId;

    public Application() {}

    public Application(int applicationId, String companyName, String role,
                       String applicationDate, String status, String notes, int userId) {
        this.applicationId = applicationId;
        this.companyName = companyName;
        this.role = role;
        this.applicationDate = applicationDate;
        this.status = status;
        this.notes = notes;
        this.userId = userId;
    }

    public int getApplicationId() { return applicationId; }
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getApplicationDate() { return applicationDate; }
    public void setApplicationDate(String applicationDate) { this.applicationDate = applicationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String toString() {
        return "\nApplication ID : " + applicationId +
               "\nCompany Name : " + companyName +
               "\nRole : " + role +
               "\nDate : " + applicationDate +
               "\nStatus : " + status +
               "\nNotes : " + notes;
    }
}