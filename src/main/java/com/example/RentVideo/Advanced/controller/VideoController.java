package com.example.RentVideo.Advanced.controller;

import com.example.RentVideo.Advanced.entity.Video;
import com.example.RentVideo.Advanced.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @GetMapping
    public List<Video> getAll() {
        return videoService.getAllVideos();
    }

    @PostMapping("/admin")
    public Video create(@RequestBody Video video) {
        return videoService.createVideo(video);
    }

    @PutMapping("/admin/{id}")
    public Video update(@PathVariable Long id,
                        @RequestBody Video video) {
        return videoService.updateVideo(id, video);
    }

    @DeleteMapping("/admin/{id}")
    public void delete(@PathVariable Long id) {
        videoService.deleteVideo(id);
    }
}
