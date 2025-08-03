package com.example.myproject;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component @RequiredArgsConstructor
public class ScheduledNotificationSender {
    private final NotificationService notificationService;
    @Value("${notification.schedule.message}")
    private String scheduledMessage;

    @Scheduled(fixedRateString = "${notification.schedule.interval}")
    public void sendScheduledNotification(){
        Notification notification = new Notification("Scheduled Notification", scheduledMessage);
        notificationService.sendNotification(notification);
    }
    
}
