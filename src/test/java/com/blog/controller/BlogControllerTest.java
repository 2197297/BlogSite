package com.blog.controller;

import com.blog.dto.BlogDto;
import com.blog.dto.BlogResponseDto;
import com.blog.entity.BlogReadModel;
import com.blog.security.JwtUtils;
import com.blog.service.BlogService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = BlogController.class,
excludeAutoConfiguration = {
		SecurityAutoConfiguration.class,
		UserDetailsServiceAutoConfiguration.class
})
class BlogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BlogService blogService;

    @MockBean
    private JwtUtils jwtUtils;

    @Test
    void testLogin_Success() throws Exception {
        when(jwtUtils.generateToken("admin")).thenReturn("mockToken");

        mockMvc.perform(post("/api/v1.0/blogsite/login/admin/password1234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mockToken"));
    }

    @Test
    void testLogin_Failure() throws Exception {
        mockMvc.perform(post("/api/v1.0/blogsite/login/user/wrongpass"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Invalid Credentials!"));
    }

    @Test
    void testAddBlog() throws Exception {
        BlogResponseDto responseDto = BlogResponseDto.builder()
                .blogName("TechBlog")
                .category("Technology")
                .article("Sample article content")
                .authorName("John Doe")
                .authorEmail("john@example.com")
                .message("Blog created successfully.")
                .createAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .wordCount(10)
                .build();

        when(blogService.addBlog(any(BlogDto.class), any())).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1.0/blogsite/user/blogs/add/TechBlog")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"blogName\":\"TechTrendsJournalDevelopmentCreated\","
                        		+ "\"category\":\"AI Tools That Will Shape 2026\","
                        		+ "\"article\":\"Before finalizing your store name, it’s critical to conduct a trademark search to ensure the name isn’t already trademarked or in use by another business in your sector. This can help avoid legal issues and rebranding costs later Consider the cultural implications and meanings of your store name in different languages (including the “urban dictionary” language), especially if you plan to market your products or services globally Consider the cultural implications and meanings of your store name in different languages (including the “urban dictionary” language), especially if you plan to market your products or services globally. Before finalizing your store name, it’s critical to conduct a trademark search to ensure the name isn’t already trademarked or in use by another business in your sector. This can help avoid legal issues and rebranding costs later Consider the cultural implications and meanings of your store name in different languages (including the “urban dictionary” language), especially if you plan to market your products or services globally Consider the cultural implications and meanings of your store name in different languages (including the “urban dictionary” language), especially if you plan to market your products or services globally\","
                        		+ "\"authorName\":\"John Doe\","
                        		+ "\"authorEmail\":\"john@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.blogName").value("TechBlog"))
                .andExpect(jsonPath("$.message").value("Blog created successfully."));
    }

    @Test
    void testGetBlogs_WithResults() throws Exception {
        BlogReadModel blog = BlogReadModel.builder().blogName("TechBlog").category("Technology").build();
        when(blogService.getBlogsByCategory("Technology")).thenReturn(List.of(blog));

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/info/Technology"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].blogName").value("TechBlog"));
    }

    @Test
    void testGetBlogs_Empty() throws Exception {
        when(blogService.getBlogsByCategory("Technology")).thenReturn(List.of());

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/info/Technology"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testGetBlogsByDuration_WithResults() throws Exception {
        BlogReadModel blog = BlogReadModel.builder().blogName("TechBlog").category("Technology").build();
        when(blogService.getBlogsByDuration(any(), any(), any())).thenReturn(List.of(blog));

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/info/duration/Technology")
                        .param("durationFromRange", "2024-01-01 00:00:00.000000")
                        .param("durationToRange", "2024-12-31 23:59:59.000000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].blogName").value("TechBlog"));
    }

    @Test
    void testGetBlogsByDuration_Empty() throws Exception {
        when(blogService.getBlogsByDuration(any(), any(), any())).thenReturn(List.of());

        mockMvc.perform(get("/api/v1.0/blogsite/blogs/info/duration/Technology")
                        .param("durationFromRange", "2024-01-01 00:00:00.000000")
                        .param("durationToRange", "2024-12-31 23:59:59.000000"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testGetAll_WithResults() throws Exception {
        BlogReadModel blog = BlogReadModel.builder().blogName("TechBlog").category("Technology").build();
        when(blogService.getAllBlogs()).thenReturn(List.of(blog));

        mockMvc.perform(get("/api/v1.0/blogsite/user/getall"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].blogName").value("TechBlog"));
    }

    @Test
    void testGetAll_Empty() throws Exception {
        when(blogService.getAllBlogs()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1.0/blogsite/user/getall"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testDelete_Success() throws Exception {
        BlogResponseDto responseDto = BlogResponseDto.builder()
                .blogName("TechBlog")
                .message("Blog deleted successfully")
                .build();

        when(blogService.deleteByBlogName("TechBlog", "John Doe")).thenReturn(responseDto);

        mockMvc.perform(delete("/api/v1.0/blogsite/user/delete/TechBlog")
                        .param("autherName", "John Doe"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Blog deleted successfully"));
    }

    @Test
    void testDelete_Failure() throws Exception {
        when(blogService.deleteByBlogName("TechBlog", "John Doe")).thenReturn("No record found");

        mockMvc.perform(delete("/api/v1.0/blogsite/user/delete/TechBlog")
                        .param("autherName", "John Doe"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("No record found"));
    }
}
