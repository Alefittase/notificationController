package com.example.myproject;

import java.time.Instant;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data @RequiredArgsConstructor @AllArgsConstructor @NoArgsConstructor
public class Notification {
    @NonNull private String title;
    private String message;
    @JsonIgnore private final Date timestamp = Date.from(Instant.now());
}