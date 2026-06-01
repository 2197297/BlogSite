package com.blog.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BlogDto {

    @NotBlank(message = "Blog name cannot be blank")
    @Size(min = 20, message = "Blog name must be at least 20 characters")
    private String blogName;

    @NotBlank(message = "Category cannot be blank")
    @Size(min = 20, message = "Category must be at least 20 characters")
    private String category;

    @NotBlank(message = "Article cannot be blank")
    @Size(min = 1000, message = "Article must be at least 1000 characters")
    private String article;

    @NotBlank(message = "Author name cannot be blank")
    private String authorName;

    @NotBlank(message = "Author email cannot be blank")
    @Email(message = "Author email must be a valid email address")
    private String authorEmail;
}
