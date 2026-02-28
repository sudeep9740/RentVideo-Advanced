package com.example.RentVideo.Advanced.controller;

import com.example.RentVideo.Advanced.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping("/{id}/rent")
    public String rent(@PathVariable Long id,
                       Authentication authentication) {

        return rentalService.rentVideo(authentication.getName(), id);
    }

    @PostMapping("/{id}/return")
    public String returnVideo(@PathVariable Long id,
                              Authentication authentication) {

        return rentalService.returnVideo(authentication.getName(), id);
    }
}