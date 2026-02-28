package com.example.RentVideo.Advanced.repository;

import com.example.RentVideo.Advanced.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
}