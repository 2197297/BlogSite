package com.blog.service;

import com.blog.dto.BlogDto;
import com.blog.dto.BlogResponseDto;
import com.blog.entity.BlogReadModel;
import com.blog.exception.BlogNotFoundException;
import com.blog.repository.BlogEventRepository;
import com.blog.repository.BlogRepository;
import com.blog.service.impl.BlogServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlogServiceImplTest {

    @Mock
    private BlogRepository blogRepository;

    @Mock
    private BlogEventRepository blogEventRepository;

    @InjectMocks
    private BlogServiceImpl blogService;

    private BlogDto blogDto;

    @BeforeEach
    void setUp() {
        blogDto = BlogDto.builder()
                .blogName("TechBlog")
                .category("Technology")
                .article("This is a long article about Java and Spring Boot testing.")
                .authorName("John Doe")
                .authorEmail("john@example.com")
                .build();
    }

    @Test
    void testAddBlog_CreatesNewBlog() {
        when(blogRepository.findByBlogName("TechBlog")).thenReturn(Optional.empty());

        BlogResponseDto response = blogService.addBlog(blogDto, "TechBlog");

        assertEquals("Blog created successfully.", response.getMessage());
        assertEquals("TechBlog", response.getBlogName());
        verify(blogRepository).save(any(BlogReadModel.class));
        verify(blogEventRepository).save(any());
    }

    @Test
    void testAddBlog_UpdatesExistingBlog() {
        BlogReadModel existingBlog = BlogReadModel.builder()
                .id("123")
                .blogName("TechBlog")
                .category("Technology")
                .article("Old article")
                .authorName("John Doe")
                .authorEmail("john@example.com")
                .timeStamp(LocalDateTime.now().minusDays(1))
                .build();

        when(blogRepository.findByBlogName("TechBlog")).thenReturn(Optional.of(existingBlog));

        BlogResponseDto response = blogService.addBlog(blogDto, "TechBlog");

        assertEquals("Blog updated successfully.", response.getMessage());
        assertEquals("TechBlog", response.getBlogName());
        verify(blogRepository).save(any(BlogReadModel.class));
        verify(blogEventRepository).save(any());
    }

    @Test
    void testGetBlogsByCategory() {
        when(blogRepository.findByCategory("Technology"))
                .thenReturn(List.of(BlogReadModel.builder().blogName("TechBlog").category("Technology").build()));

        List<BlogReadModel> blogs = blogService.getBlogsByCategory("Technology");

        assertFalse(blogs.isEmpty());
        assertEquals("TechBlog", blogs.get(0).getBlogName());
    }

    @Test
    void testGetAllBlogs() {
        when(blogRepository.findAll())
                .thenReturn(List.of(BlogReadModel.builder().blogName("TechBlog").category("Technology").build()));

        List<BlogReadModel> blogs = blogService.getAllBlogs();

        assertFalse(blogs.isEmpty());
        assertEquals("TechBlog", blogs.get(0).getBlogName());
    }

    @Test
    void testDeleteByBlogName_RecordDeletedSuccessfully() {
        BlogReadModel existingBlog = BlogReadModel.builder()
                .id("123")
                .blogName("TechBlog")
                .category("Technology")
                .article("This is a test article about Java.")
                .authorName("John Doe")
                .authorEmail("john@example.com")
                .timeStamp(LocalDateTime.now().minusDays(1))
                .build();

        when(blogRepository.findByBlogNameAndAuthorName("TechBlog", "John Doe"))
                .thenReturn(Optional.of(existingBlog));

        BlogResponseDto response = blogService.deleteByBlogName("TechBlog", "John Doe");

        assertEquals("Blog deleted successfully", response.getMessage());
        assertEquals("TechBlog", response.getBlogName());
        verify(blogRepository).deleteByBlogNameAndAuthorName("TechBlog", "John Doe");
    }

    @Test
    void testDeleteByBlogName_NoRecordFoundThrowsException() {
        when(blogRepository.findByBlogNameAndAuthorName("TechBlog", "John Doe"))
                .thenReturn(Optional.empty());

        BlogNotFoundException exception = assertThrows(
                BlogNotFoundException.class,
                () -> blogService.deleteByBlogName("TechBlog", "John Doe")
        );

        assertEquals("No record found for blog: TechBlog by author: John Doe", exception.getMessage());
        verify(blogRepository, never()).deleteByBlogNameAndAuthorName(anyString(), anyString());
    }
}
