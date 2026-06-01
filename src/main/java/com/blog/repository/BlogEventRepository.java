
package com.blog.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.blog.entity.BlogEvent;
import java.util.List;

public interface BlogEventRepository extends MongoRepository<BlogEvent, String> {

 List<BlogEvent> findByAggregatedId(String aggregatedId);
 
}
