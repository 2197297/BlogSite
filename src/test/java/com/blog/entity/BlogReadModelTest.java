package com.blog.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

public class BlogReadModelTest {

    @Test
    void builder_ShouldCreateEntityWithAllFields() {
        // Arrange
        LocalDateTime now = LocalDateTime.now();

        // Act
        BlogReadModel blog = BlogReadModel.builder()
                .id("123")
                .blogName("Tech Innovations")
                .category("Technology")
                .build();

        // Assert
        assertThat(blog.getId()).isEqualTo("123");
        assertThat(blog.getBlogName()).isEqualTo("Tech Innovations");
        assertThat(blog.getCategory()).isEqualTo("Technology");
    }

    @Test
    void equalsAndHashCode_ShouldWorkForSameValues() {
        BlogReadModel blog1 = BlogReadModel.builder()
                .id("123")
                .blogName("Tech Innovations")
                .category("Technology")
                .build();

        BlogReadModel blog2 = BlogReadModel.builder()
                .id("123")
                .blogName("Tech Innovations")
                .category("Technology")
                .build();

        assertThat(blog1).isEqualTo(blog2);
        assertThat(blog1.hashCode()).isEqualTo(blog2.hashCode());
    }

    @Test
    void toString_ShouldContainFieldValues() {
        BlogReadModel blog = BlogReadModel.builder()
                .id("123")
                .blogName("Tech Innovations")
                .category("Technology")
                .build();

        String blogString = blog.toString();

        assertThat(blogString).contains("123");
        assertThat(blogString).contains("Tech Innovations");
        assertThat(blogString).contains("Technology");
    }

    @Test
    void settersAndGetters_ShouldUpdateValues() {
        BlogReadModel blog = new BlogReadModel();
        blog.setId("456");
        blog.setBlogName("AI Future");
        blog.setCategory("Science");

        assertThat(blog.getId()).isEqualTo("456");
        assertThat(blog.getBlogName()).isEqualTo("AI Future");
        assertThat(blog.getCategory()).isEqualTo("Science");
    }
}
