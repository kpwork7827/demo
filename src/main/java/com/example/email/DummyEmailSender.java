package com.example.email;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DummyEmailSender {
    public void send(EmailMessage message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        System.out.println("Dummy email sent successfully");
        System.out.println("Timestamp : " + timestamp);
        System.out.println("From      : " + message.from());
        System.out.println("To        : " + message.to());
        System.out.println("Subject   : " + message.subject());
        System.out.println("Body      : " + message.body());
    }
}