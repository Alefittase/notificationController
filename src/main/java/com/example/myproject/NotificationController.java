package com.example.myproject;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController @RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService notificationService;
    private final RecipientRepository recipientRepository;

    public NotificationController(NotificationService notificationService, RecipientRepository recipientRepository) {
        this.notificationService = notificationService;
        this.recipientRepository = recipientRepository;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody Notification notification) {
        try {
            if (notification.getRecipient() != null && notification.getRecipient().getId() != null) {
                UUID recipientId = notification.getRecipient().getId();
                Recipient recipient = recipientRepository.findById(recipientId)
                    .orElseThrow(() -> new IllegalArgumentException("Recipient not found"));
                notification.setRecipient(recipient);
            }
            notificationService.sendNotification(notification);
            return ResponseEntity.ok("Notification sent successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications() {
        List<Notification> notifications = notificationService.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }
}