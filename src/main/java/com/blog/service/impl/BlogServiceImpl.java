package com.blog.service.impl;

import com.blog.dto.BlogDto;
import com.blog.dto.BlogResponseDto;
import com.blog.entity.BlogEvent;
import com.blog.entity.BlogReadModel;
import com.blog.exception.BlogNotFoundException;
import com.blog.factory.BlogFactory;
import com.blog.repository.BlogEventRepository;
import com.blog.repository.BlogRepository;
import com.blog.service.BlogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BlogServiceImpl implements BlogService {

    private final BlogRepository repository;
    private final BlogEventRepository blogEventRepository;

    @Override
    public BlogResponseDto addBlog(BlogDto dto, String blogName) {
        LocalDateTime now = LocalDateTime.now();
        String targetId;
        String eventType;
        String message;
        LocalDateTime createdAt;

        Optional<BlogReadModel> existingBlog = repository.findByBlogName(blogName);

        BlogReadModel blog;
        if (existingBlog.isPresent()) {
            BlogReadModel managedModel = existingBlog.get();
            targetId = managedModel.getId();
            eventType = "BLOG_UPDATED";
            createdAt = managedModel.getTimeStamp();
            message = "Blog updated successfully.";

            blog = BlogReadModel.builder()
                    .id(targetId)
                    .article(dto.getArticle())
                    .authorName(dto.getAuthorName())
                    .authorEmail(dto.getAuthorEmail())
                    .category(managedModel.getCategory())
                    .blogName(managedModel.getBlogName())
                    .timeStamp(managedModel.getTimeStamp())
                    .build();

            log.info("Updating existing blog: {}", blogName);
        } else {
            targetId = UUID.randomUUID().toString();
            eventType = "BLOG_CREATED";
            createdAt = now;
            message = "Blog created successfully.";
            blog = BlogFactory.create(dto);
            blog.setId(targetId);
            blog.setTimeStamp(now);
            log.info("Creating new blog: {}", blogName);
        }

        repository.save(blog);

        int wordCount = dto.getArticle().trim().split("\\s+").length;
        Map<String, String> dataPayload = new HashMap<>();
        dataPayload.put("blogName", blog.getBlogName());
        dataPayload.put("category", blog.getCategory());
        dataPayload.put("article", dto.getArticle());
        dataPayload.put("authorName", dto.getAuthorName());
        dataPayload.put("authorEmail", dto.getAuthorEmail());
        dataPayload.put("wordCount", String.valueOf(wordCount));
        dataPayload.put("createdAt", now.toString());

        BlogEvent event = BlogEvent.builder()
                .aggregatedId(targetId)
                .eventType(eventType)
                .data(dataPayload)
                .build();
        blogEventRepository.save(event);

        log.info("Event logged: {} for blog {}", eventType, blogName);

        return BlogResponseDto.builder()
                .article(dto.getArticle())
                .authorEmail(dto.getAuthorEmail())
                .blogName(dto.getBlogName())
                .category(dto.getCategory())
                .createAt(createdAt)
                .updatedAt(now)
                .wordCount(wordCount)
                .authorName(dto.getAuthorName())
                .message(message)
                .build();
    }

    @Override
    public List<BlogReadModel> getBlogsByCategory(String category) {
        log.info("Fetching blogs by category: {}", category);
        return repository.findByCategory(category);
    }

    @Override
    public List<BlogReadModel> getAllBlogs() {
        log.info("Fetching all blogs");
        return repository.findAll();
    }

    @Override
    @Transactional
    public BlogResponseDto deleteByBlogName(String blogName, String authorName) {
        return repository.findByBlogNameAndAuthorName(blogName, authorName)
                .map(dto -> {
                    repository.deleteByBlogNameAndAuthorName(blogName, authorName);
                    int totalWords = dto.getArticle().trim().split("\\s+").length;
                    log.info("Blog deleted successfully: {} by {}", blogName, authorName);

                    return BlogResponseDto.builder()
                            .article(dto.getArticle())
                            .authorEmail(dto.getAuthorEmail())
                            .blogName(dto.getBlogName())
                            .category(dto.getCategory())
                            .createAt(LocalDateTime.now())
                            .wordCount(totalWords)
                            .authorName(dto.getAuthorName())
                            .message("Blog deleted successfully")
                            .build();
                })
                .orElseThrow(() -> new BlogNotFoundException(
                        "No record found for blog: " + blogName + " by author: " + authorName));
    }

    
    @Override
    public List<BlogReadModel> getBlogsByDuration(String category, LocalDateTime durationFromRange, LocalDateTime durationToRange) {
    	return repository.getBlogsByDuration(category, durationFromRange, durationToRange);
    }
}
