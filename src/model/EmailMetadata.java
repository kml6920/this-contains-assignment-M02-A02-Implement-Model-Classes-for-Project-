package model;

public class EmailMetadata {
    private String sender;
    private String subject;
    private String date;

    public EmailMetadata(String sender, String subject, String date) {
        this.sender = sender;
        this.subject = subject;
        this.date = date;
    }

    @Override
    public String toString() {
        return sender + " | " + subject + " | " + date;
    }
}
