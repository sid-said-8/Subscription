package com.hms2n.service;


import com.hms2n.entity.Subscription;
import com.hms2n.payload.LoginDto;
import com.hms2n.repository.SubscriptionRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.logging.Filter;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    private JWTService jwtService;

    public SubscriptionService(SubscriptionRepository subscriptionRepository, JWTService jwtService) {
        this.subscriptionRepository = subscriptionRepository;
        this.jwtService = jwtService;
    }


    public Subscription craeteSubscription(Subscription subs) {
        String encryptedPassword = BCrypt.hashpw(subs.getPassword(), BCrypt.gensalt(5));
        subs.setPassword(encryptedPassword);
        Subscription savedEntity = subscriptionRepository.save(subs);
        return savedEntity;
    }

    public String verifyLogin(LoginDto dto) {
        Optional<Subscription> byUsername =
                subscriptionRepository.findByUsername(dto.getUsername());
        if(byUsername.isPresent()){
            Subscription subs = byUsername.get();
            if(BCrypt.checkpw(dto.getPassword(),subs.getPassword())){

                String token = jwtService.generateToken(subs.getUsername());
                return token;
            }return null;
        }return null;
    }
    
}
