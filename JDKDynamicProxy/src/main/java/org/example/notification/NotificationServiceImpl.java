package org.example.notification;

public class NotificationServiceImpl implements NotificationService{


    @Override
    public void sendEmail(String to, String message) {
        System.out.println("To: " + to);
        System.out.println("Body: " + message);
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println("To: " + to);
        System.out.println("Body: " + message);
    }
}
