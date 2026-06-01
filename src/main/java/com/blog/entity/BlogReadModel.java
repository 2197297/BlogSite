
package com.blog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "blogs")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlogReadModel {

 @Id
 private String id;
 private String blogName;
 private String category;
 @Column(columnDefinition = "TEXT")
 private String article;
 private String authorName;
 private String authorEmail;
 private LocalDateTime timeStamp;

}
