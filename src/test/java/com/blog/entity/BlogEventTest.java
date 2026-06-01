package com.blog.entity;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class BlogEventTest {

    @Test
    void builder_ShouldCreateEntityWithAllFields() {
        // Arrange
        LocalDateTime now = LocalDateTime.now();

        // Act
        BlogEvent event = BlogEvent.builder()
                .id("evt-001")
                .aggregatedId("blog-123")
                .eventType("CREATED")
                .timeStamp(now)
                .data(Map.of("title", "My First Blog", "author", "Jane Doe"))
                .build();

        // Assert
        assertThat(event.getId()).isEqualTo("evt-001");
        assertThat(event.getAggregatedId()).isEqualTo("blog-123");
        assertThat(event.getEventType()).isEqualTo("CREATED");
        assertThat(event.getTimeStamp()).isEqualTo(now);
        assertThat(event.getData()).containsEntry("title", "My First Blog");
    }

    @Test
    void equalsAndHashCode_ShouldWorkForSameValues() {
        LocalDateTime now = LocalDateTime.now();

        BlogEvent event1 = BlogEvent.builder()
                .id("evt-001")
                .aggregatedId("blog-123")
                .eventType("CREATED")
                .timeStamp(now)
                .data(Map.of("title", "My First Blog"))
                .build();

        BlogEvent event2 = BlogEvent.builder()
                .id("evt-001")
                .aggregatedId("blog-123")
                .eventType("CREATED")
                .timeStamp(now)
                .data(Map.of("title", "My First Blog"))
                .build();

        assertThat(event1).isEqualTo(event2);
        assertThat(event1.hashCode()).isEqualTo(event2.hashCode());
    }

    @Test
    void toString_ShouldContainFieldValues() {
        BlogEvent event = BlogEvent.builder()
                .id("evt-002")
                .aggregatedId("blog-456")
                .eventType("UPDATED")
                .data(Map.of("field", "category", "value", "Tech"))
                .build();

        String eventString = event.toString();

        assertThat(eventString).contains("evt-002");
        assertThat(eventString).contains("blog-456");
        assertThat(eventString).contains("UPDATED");
        assertThat(eventString).contains("Tech");
    }

    @Test
    void settersAndGetters_ShouldUpdateValues() {
        BlogEvent event = new BlogEvent();
        event.setId("evt-003");
        event.setAggregatedId("blog-789");
        event.setEventType("DELETED");
        event.setTimeStamp(LocalDateTime.of(2026, 6, 1, 20, 0));
        event.setData(Map.of("reason", "cleanup"));

        assertThat(event.getId()).isEqualTo("evt-003");
        assertThat(event.getAggregatedId()).isEqualTo("blog-789");
        assertThat(event.getEventType()).isEqualTo("DELETED");
        assertThat(event.getTimeStamp()).isEqualTo(LocalDateTime.of(2026, 6, 1, 20, 0));
        assertThat(event.getData()).containsEntry("reason", "cleanup");
    }
}
