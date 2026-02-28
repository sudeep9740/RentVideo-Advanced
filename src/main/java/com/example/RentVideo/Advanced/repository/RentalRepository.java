package com.example.RentVideo.Advanced.repository;

import com.example.RentVideo.Advanced.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    long countByUserAndReturnedFalse(User user);

    Optional<Rental> findByUserAndVideoAndReturnedFalse(User user, Video video);
}