package com.blog.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

public class BlogResponseDtoTest {

    @Test
    void builder_ShouldCreateDtoWithAllFields() {
        LocalDateTime now = LocalDateTime.now();

        BlogResponseDto dto = BlogResponseDto.builder()
                .blogName("Tech Trends")
                .category("Technology")
                .article("Latest in AI")
                .authorName("Jane Doe")
                .authorEmail("jane@example.com")
                .wordCount(1200)
                .message("Published successfully")
                .createAt(now)
                .updatedAt(now.plusHours(1))
                .build();

        assertThat(dto.getBlogName()).isEqualTo("Tech Trends");
        assertThat(dto.getCategory()).isEqualTo("Technology");
        assertThat(dto.getArticle()).isEqualTo("Latest in AI");
        assertThat(dto.getAuthorName()).isEqualTo("Jane Doe");
        assertThat(dto.getAuthorEmail()).isEqualTo("jane@example.com");
        assertThat(dto.getWordCount()).isEqualTo(1200);
        assertThat(dto.getMessage()).isEqualTo("Published successfully");
        assertThat(dto.getCreateAt()).isEqualTo(now);
        assertThat(dto.getUpdatedAt()).isEqualTo(now.plusHours(1));
    }

    @Test
    void equalsAndHashCode_ShouldWorkForSameValues() {
        LocalDateTime now = LocalDateTime.now();
        BlogResponseDto dto1 = BlogResponseDto.builder()
                .blogName("Tech Trends")
                .category("Technology")
                .article("Latest in AI")
                .authorName("Jane Doe")
                .authorEmail("jane@example.com")
                .wordCount(1200)
                .message("Published successfully")
                .createAt(now)
                .updatedAt(now)
                .build();

        BlogResponseDto dto2 = BlogResponseDto.builder()
                .blogName("Tech Trends")
                .category("Technology")
                .article("Latest in AI")
                .authorName("Jane Doe")
                .authorEmail("jane@example.com")
                .wordCount(1200)
                .message("Published successfully")
                .createAt(now)
                .updatedAt(now)
                .build();

        assertThat(dto1).isEqualTo(dto2);
        assertThat(dto1.hashCode()).isEqualTo(dto2.hashCode());
    }

    @Test
    void toString_ShouldContainFieldValues() {
        BlogResponseDto dto = BlogResponseDto.builder()
                .blogName("Tech Trends")
                .category("Technology")
                .article("Latest in AI")
                .authorName("Jane Doe")
                .authorEmail("jane@example.com")
                .wordCount(1200)
                .message("Published successfully")
                .build();

        String dtoString = dto.toString();

        assertThat(dtoString).contains("Tech Trends");
        assertThat(dtoString).contains("Jane Doe");
        assertThat(dtoString).contains("Latest in AI");
    }
}

