package com.alga.postservice.postservice.service;

import com.alga.postservice.postservice.api.model.PostProcessingData;
import com.alga.postservice.postservice.domain.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {

    private final PostRepository repository;

    @Transactional
    public void updatePost(PostProcessingData postProcessingData) {
        repository.findById(postProcessingData.getPostId())
                .ifPresentOrElse(post -> {
                    post.setWordCount(postProcessingData.getWordCount());
                    post.setCalculatedValue(postProcessingData.getCalculatedValue());

                }, () -> log.info("Post not found when updating post with message received"));
    }

}
