package com.example.myproject;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data 
@Entity 
@AllArgsConstructor 
@RequiredArgsConstructor 
public class Recipient {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) 
    private UUID id;
    private String name;
    private String email;
    private String phoneNumber;
    private UUID pushNotificationId;
}
