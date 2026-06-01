package com.blog.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BlogDtoTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void validBlogDto_ShouldHaveNoViolations() {
        BlogDto dto = BlogDto.builder()
                .blogName("This is a valid blog name with more than 20 chars")
                .category("This is a valid category with more than 20 chars")
                .article("A".repeat(1000)) // at least 1000 characters
                .authorName("John Doe")
                .authorEmail("john.doe@example.com")
                .build();

        Set<ConstraintViolation<BlogDto>> violations = validator.validate(dto);

        assertThat(violations).isEmpty();
    }

    @Test
    void blankBlogName_ShouldFailValidation() {
        BlogDto dto = BlogDto.builder()
                .blogName("")
                .category("This is a valid category with more than 20 chars")
                .article("A".repeat(1000))
                .authorName("John Doe")
                .authorEmail("john.doe@example.com")
                .build();

        Set<ConstraintViolation<BlogDto>> violations = validator.validate(dto);

        assertThat(violations).anyMatch(v -> v.getMessage().equals("Blog name cannot be blank"));
    }

    @Test
    void shortCategory_ShouldFailValidation() {
        BlogDto dto = BlogDto.builder()
                .blogName("This is a valid blog name with more than 20 chars")
                .category("Too short")
                .article("A".repeat(1000))
                .authorName("John Doe")
                .authorEmail("john.doe@example.com")
                .build();

        Set<ConstraintViolation<BlogDto>> violations = validator.validate(dto);

        assertThat(violations).anyMatch(v -> v.getMessage().equals("Category must be at least 20 characters"));
    }

    @Test
    void shortArticle_ShouldFailValidation() {
        BlogDto dto = BlogDto.builder()
                .blogName("This is a valid blog name with more than 20 chars")
                .category("This is a valid category with more than 20 chars")
                .article("Too short")
                .authorName("John Doe")
                .authorEmail("john.doe@example.com")
                .build();

        Set<ConstraintViolation<BlogDto>> violations = validator.validate(dto);

        assertThat(violations).anyMatch(v -> v.getMessage().equals("Article must be at least 1000 characters"));
    }

}
