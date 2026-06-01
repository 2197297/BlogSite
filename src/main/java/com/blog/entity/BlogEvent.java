
package com.blog.entity;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "blog_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlogEvent {
	
@Id
 private String id;
 private String aggregatedId;
 private String eventType;
 private LocalDateTime timeStamp;
 private Map<String, String> data; 
 
}
