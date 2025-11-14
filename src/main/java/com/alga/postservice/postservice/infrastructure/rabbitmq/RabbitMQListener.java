package com.alga.postservice.postservice.infrastructure.rabbitmq;

import com.alga.postservice.postservice.api.model.PostProcessingData;
import com.alga.postservice.postservice.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

import static com.alga.postservice.postservice.infrastructure.rabbitmq.RabbitMQConfig.QUEUE_RESULT;

@Component
@Slf4j
@RequiredArgsConstructor
public class RabbitMQListener {

    private final PostService service;

    @RabbitListener(queues = QUEUE_RESULT)
    public void handle(@Payload PostProcessingData postProcessingData) {
        UUID postId = postProcessingData.getPostId();
        Long wordCount = postProcessingData.getWordCount();
        BigDecimal calculatedValue = postProcessingData.getCalculatedValue();

        log.info("Post processed received to update: postId: {}, wordCount: {}, calculatedValue: {}",
                postId, wordCount, calculatedValue);

        service.updatePost(postProcessingData);
    }
}
