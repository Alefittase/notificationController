package com.example.myproject;

import java.util.List;

public interface NotificationService {
    void sendNotification(Notification notification);
    List<Notification> getAllNotifications();
}