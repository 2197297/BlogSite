
package com.blog.dto;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BlogResponseDto {

 private String blogName;
 private String category;
 private String article;
 private String authorName;
 private String authorEmail;
 private int wordCount;
 private String message;
 private LocalDateTime createAt;
 private LocalDateTime updatedAt;

}
