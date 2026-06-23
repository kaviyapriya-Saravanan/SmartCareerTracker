package model;

public class InterviewNote {
    private int noteId;
    private int applicationId;
    private String question;
    private String answer;
    private String feedback;

    public InterviewNote() {}

    public InterviewNote(int noteId, int applicationId, String question,
                         String answer, String feedback) {
        this.noteId = noteId;
        this.applicationId = applicationId;
        this.question = question;
        this.answer = answer;
        this.feedback = feedback;
    }

    public int getNoteId() { return noteId; }
    public void setNoteId(int noteId) { this.noteId = noteId; }
    public int getApplicationId() { return applicationId; }
    public void setApplicationId(int applicationId) { this.applicationId = applicationId; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public String toString() {
        return "\nNote ID : " + noteId +
               "\nApplication ID : " + applicationId +
               "\nQuestion : " + question +
               "\nAnswer : " + answer +
               "\nFeedback : " + feedback;
    }
}