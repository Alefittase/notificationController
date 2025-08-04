package com.example.myproject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner{
    private final NotificationService notificationService;

    public StartupRunner(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    @Override
    public void run(String... args){
        Notification notification = new Notification("System Notification", "Application started! Sending a test notification.");
        notificationService.sendNotification(notification);
    }
}
