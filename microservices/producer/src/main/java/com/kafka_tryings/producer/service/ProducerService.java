package com.kafka_tryings.producer.service;

import com.kafka.commons.events.photo.AddUserProfilePhotoEvent;
import com.kafka.commons.events.video.AddVideoToCourseEvent;

public interface ProducerService {
    void publishAddUserProfilePhotoEvent(AddUserProfilePhotoEvent event);

    void publishAddVideoToCourseEvent(AddVideoToCourseEvent event);
}
