package org.example;

import org.example.notification.NotificationService;
import org.example.notification.NotificationServiceImpl;

import java.lang.reflect.Proxy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        NotificationService notificationServiceImpl = new NotificationServiceImpl();
        NotificationService proxyService = (NotificationService) Proxy.newProxyInstance(
                NotificationService.class.getClassLoader(),
                new Class[]{NotificationService.class},
                new LoggingHandler(notificationServiceImpl)
        );

        proxyService.sendEmail("Ahmed", "Hello body from proxy");

    }
}
