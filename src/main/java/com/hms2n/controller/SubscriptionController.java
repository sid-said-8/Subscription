package com.hms2n.controller;


import com.hms2n.entity.Subscription;
import com.hms2n.payload.LoginDto;
import com.hms2n.repository.SubscriptionRepository;
import com.hms2n.service.SubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/subscription")
public class SubscriptionController {

    private SubscriptionService subscriptionService;
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionController(SubscriptionService subscriptionService,
                                  SubscriptionRepository subscriptionRepository) {
        this.subscriptionService = subscriptionService;
        this.subscriptionRepository = subscriptionRepository;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> createSubscriptions(@RequestBody Subscription subs) {
        Optional<Subscription> opUsername = subscriptionRepository.findByUsername(subs.getUsername());
        if (opUsername.isPresent()) {
            return new ResponseEntity<>("Username already exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        Optional<Subscription> opEmail = subscriptionRepository.findByEmail(subs.getEmail());
        if (opEmail.isPresent()) {
            return new ResponseEntity<>("Email already exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        Subscription subscription = subscriptionService.craeteSubscription(subs);
        return new ResponseEntity<>(subscription, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        String token = subscriptionService.verifyLogin(dto);
        if (token != null) {
            return new ResponseEntity<>(token, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("INVALID USERNAME/PASSWORD", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}