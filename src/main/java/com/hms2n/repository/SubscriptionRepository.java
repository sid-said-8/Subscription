package com.hms2n.repository;

import com.hms2n.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUsername(String username);

    Optional<Subscription> findByEmail(String email);
}