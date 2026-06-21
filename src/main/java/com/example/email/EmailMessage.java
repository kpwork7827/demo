package com.example.email;

public class EmailMessage {
    private final String from;
    private final String to;
    private final String subject;
    private final String body;

    public EmailMessage(String from, String to, String subject, String body) {
        this.from = requireText(from, "from");
        this.to = requireText(to, "to");
        this.subject = requireText(subject, "subject");
        this.body = requireText(body, "body");
    }

    public String from() {
        return from;
    }

    public String to() {
        return to;
    }

    public String subject() {
        return subject;
    }

    public String body() {
        return body;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value.trim();
    }
}