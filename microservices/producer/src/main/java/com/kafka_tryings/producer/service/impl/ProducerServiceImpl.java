package com.kafka_tryings.producer.service.impl;

import com.kafka.commons.events.photo.AddUserProfilePhotoEvent;
import com.kafka.commons.events.video.AddVideoToCourseEvent;
import com.kafka_tryings.producer.service.ProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.kafka.commons.topics.PhotoTopics.ADD_PROFILE_PHOTO_TOPIC;
import static com.kafka.commons.topics.VideoTopics.ADD_VIDEO_TO_COURSE_TOPIC;

@Service
public class ProducerServiceImpl implements ProducerService {
    private static final Logger log = LoggerFactory.getLogger(ProducerServiceImpl.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public ProducerServiceImpl(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishAddUserProfilePhotoEvent(AddUserProfilePhotoEvent event) {
        kafkaTemplate.send(ADD_PROFILE_PHOTO_TOPIC, event);
        this.writeLog(ADD_PROFILE_PHOTO_TOPIC, event);
    }

    @Override
    public void publishAddVideoToCourseEvent(AddVideoToCourseEvent event) {
        kafkaTemplate.send(ADD_VIDEO_TO_COURSE_TOPIC, event);
        this.writeLog(ADD_VIDEO_TO_COURSE_TOPIC, event);
    }


    private void writeLog(String topic, Object event) {
        log.info("Message sent to {}", topic);
        log.info("Message payload {}", event);
    }

}
