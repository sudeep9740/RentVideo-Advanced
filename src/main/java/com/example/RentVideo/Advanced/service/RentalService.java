package com.example.RentVideo.Advanced.service;

import com.example.RentVideo.Advanced.entity.*;
import com.example.RentVideo.Advanced.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public String rentVideo(String email, Long videoId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        if (rentalRepository.countByUserAndReturnedFalse(user) >= 2) {
            throw new RuntimeException("Maximum 2 rentals allowed");
        }

        if (!video.isAvailable()) {
            throw new RuntimeException("Video not available");
        }

        video.setAvailable(false);

        Rental rental = Rental.builder()
                .user(user)
                .video(video)
                .returned(false)
                .build();

        rentalRepository.save(rental);

        return "Video rented successfully";
    }

    public String returnVideo(String email, Long videoId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        Rental rental = rentalRepository
                .findByUserAndVideoAndReturnedFalse(user, video)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setReturned(true);
        video.setAvailable(true);

        rentalRepository.save(rental);

        return "Video returned successfully";
    }
}