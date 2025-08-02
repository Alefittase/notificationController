package com.example.myproject;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j @Service
public class SimpleNotificationService implements NotificationService{
    @Override
    public void sendNotification(Notification notification){
        log.info(notification.toString());
    }
}
