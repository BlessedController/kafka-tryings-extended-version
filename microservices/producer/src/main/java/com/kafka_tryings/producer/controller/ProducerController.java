package com.kafka_tryings.producer.controller;

import com.kafka.commons.events.photo.AddUserProfilePhotoEvent;
import com.kafka.commons.events.video.AddVideoToCourseEvent;
import com.kafka_tryings.producer.service.ProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/producer")
public class ProducerController {

    private final ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish-photo-event")
    ResponseEntity<Void> publishAddUserProfilePhotoEvent(@RequestBody AddUserProfilePhotoEvent event) {
        producerService.publishAddUserProfilePhotoEvent(event);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/publish-video-event")
    ResponseEntity<Void> publishAddVideoToCourseEvent(@RequestBody AddVideoToCourseEvent event) {
        producerService.publishAddVideoToCourseEvent(event);
        return ResponseEntity.noContent().build();
    }


}

