package com.example.myproject;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data @RequiredArgsConstructor @AllArgsConstructor @NoArgsConstructor @Entity @Table(name = "notifications")
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private UUID id;
    @NonNull @NotBlank(message="Title required") private String title;
    private String message;
    @JsonIgnore private final Date timestamp = Date.from(Instant.now());
    private Channel channel;
    
    @ManyToOne private  Recipient recipient;
    
    public Notification(String title, String message){
        this.title = title;
        this.message = message;
        this.channel = Channel.UNKNOWN;
    }
}