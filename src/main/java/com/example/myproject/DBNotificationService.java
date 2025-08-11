package com.example.myproject;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j @Service @RequiredArgsConstructor
public class DBNotificationService implements NotificationService{
    private final NotificationRepository notificationRepository;

    @Override
    public void sendNotification(Notification notification) {
        notificationRepository.save(notification);
        log.info("Notification saved and sent: {}", notification);
    }

    @Override
    public List<Notification> getAllNotifications(){
        return notificationRepository.findAll();
    }
}
