package com.blog.controller;

import com.blog.dto.BlogDto;
import com.blog.dto.BlogResponseDto;
import com.blog.entity.BlogReadModel;
import com.blog.security.JwtUtils;
import com.blog.service.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/v1.0/blogsite")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService service;
    private final JwtUtils jwtUtils;

    @PostMapping("/login/{userId}/{password}")
    public ResponseEntity<Map<String, String>> login(@PathVariable String userId, @PathVariable String password) {
    	
        log.info("Login attempt for userId={}", userId);
        if ("admin".equals(userId) && "password1234".equals(password)) {
            String token = jwtUtils.generateToken(userId);
            log.info("Login successful for userId={}", userId);
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            log.warn("Invalid login attempt for userId={}", userId);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid Credentials!"));
        }
    }

    @PostMapping("/user/blogs/add/{blogname}")
    public ResponseEntity<BlogResponseDto> addBlog(@PathVariable String blogname, @Valid @RequestBody BlogDto dto) {
    	
        log.info("Adding/Updating blog with name={}", blogname);
        BlogResponseDto responseDto = service.addBlog(dto, blogname);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/blogs/info/{category}")
    public ResponseEntity<List<BlogReadModel>> getBlogs(@PathVariable String category) {
    	
        log.info("Fetching blogs by category={}", category);
        List<BlogReadModel> blogs = service.getBlogsByCategory(category);
        return blogs.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(blogs);
    }

    @GetMapping("/blogs/info/duration/{category}")
    public ResponseEntity<List<BlogReadModel>> getBlogsByDuration(
            @PathVariable String category,
            @RequestParam("durationFromRange") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS") LocalDateTime fromRange,
            @RequestParam("durationToRange") @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS") LocalDateTime toRange) {

        log.info("Fetching blogs by category={} between {} and {}", category, fromRange, toRange);
        List<BlogReadModel> blogs = service.getBlogsByDuration(category, fromRange, toRange);
        return blogs.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(blogs);
    }

    @GetMapping("/user/getall")
    public ResponseEntity<List<BlogReadModel>> getAll() {
    	
        log.info("Fetching all blogs");
        List<BlogReadModel> blogs = service.getAllBlogs();
        return blogs.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(blogs);
    }

    @DeleteMapping("/user/delete/{blogname}")
    public ResponseEntity<?> delete(@PathVariable String blogname, @RequestParam String autherName) {
    	
        log.info("Deleting blog with name={} by author={}", blogname, autherName);
        Object result = service.deleteByBlogName(blogname, autherName);

        if (result instanceof String && "No record found".equals(result)) {
            log.warn("Delete failed: No record found for blogname={} and author={}", blogname, autherName);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }

        log.info("Blog deleted successfully: blogname={} by author={}", blogname, autherName);
        return ResponseEntity.ok(result);
    }
}
