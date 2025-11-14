package com.alga.postservice.postservice.api.controller;

import com.alga.postservice.postservice.api.model.PostInput;
import com.alga.postservice.postservice.api.model.PostOutput;
import com.alga.postservice.postservice.api.model.PostProcessingInput;
import com.alga.postservice.postservice.api.model.PostSummaryOutput;
import com.alga.postservice.postservice.common.IdGenerator;
import com.alga.postservice.postservice.domain.model.Post;
import com.alga.postservice.postservice.domain.repository.PostRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;
import java.util.stream.Collectors;

import static com.alga.postservice.postservice.infrastructure.rabbitmq.RabbitMQConfig.FANOUT_PROCESSING_EXCHANGE;

@RestController
@RequestMapping("api/posts")
@RequiredArgsConstructor
@Slf4j
public class PostController {

    private final PostRepository repository;
    private final RabbitTemplate rabbitTemplate;

    @GetMapping
    public Page<PostSummaryOutput> search(@PageableDefault Pageable pageable) {
        Page<Post> posts = repository.findAll(pageable);
        return posts.map(post ->
                PostSummaryOutput.builder()
                        .id(post.getId())
                        .title(post.getTitle())
                        .summary(post.getBody().lines().limit(3).collect(Collectors.joining()))
                        .author(post.getAuthor())
                        .build());
    }

    @GetMapping("{postId}")
    public PostOutput getOne(@PathVariable UUID postId) {
        Post post = repository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return convertToModel(post);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostOutput create(@RequestBody @Valid PostInput input) {

        PostProcessingInput payload = PostProcessingInput.builder()
                .postId(IdGenerator.generateTimeBasedUUID())
                .postBody(input.getBody())
                .build();

        rabbitTemplate.convertAndSend(FANOUT_PROCESSING_EXCHANGE, "", payload);
        log.info("Posting message to TextProcessorService queue: {}", payload);

        Post post = Post.builder()
                .id(payload.getPostId())
                .title(input.getTitle())
                .body(input.getBody())
                .author(input.getAuthor())
                .build();

        post = repository.saveAndFlush(post);

        return convertToModel(post);
    }

    private PostOutput convertToModel(Post post) {
        return PostOutput.builder()
                .id(post.getId())
                .title(post.getTitle())
                .body(post.getBody())
                .author(post.getAuthor())
                .wordCount(post.getWordCount())
                .calculatedValue(post.getCalculatedValue())
                .build();
    }
}
