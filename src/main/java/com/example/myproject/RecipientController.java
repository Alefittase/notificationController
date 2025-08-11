// RecipientController.java (new file)
package com.example.myproject;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController @RequestMapping("/recipients") @RequiredArgsConstructor
public class RecipientController {
    
    private final RecipientRepository recipientRepository;

    @PostMapping
    public ResponseEntity<Recipient> createRecipient(@RequestBody Recipient recipient) {
        Recipient savedRecipient = recipientRepository.save(recipient);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipient);
    }

    @GetMapping
    public ResponseEntity<List<Recipient>> getAllRecipients() {
        List<Recipient> recipients = recipientRepository.findAll();
        return ResponseEntity.ok(recipients);
    }
}