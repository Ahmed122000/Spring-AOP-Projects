package org.example.notification;

public interface NotificationService {
    public void sendEmail(String to, String message);

    public void sendSms(String to, String message);
}
