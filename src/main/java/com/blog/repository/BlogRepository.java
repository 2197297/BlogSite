
package com.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.blog.entity.BlogReadModel;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BlogRepository extends JpaRepository<BlogReadModel, Long> {

 List<BlogReadModel> findByCategory(String category);
 Optional<BlogReadModel> findByBlogName(String blogName);
 Optional<BlogReadModel> findByBlogNameAndAuthorName(String blogName, String authorName);
 void deleteByBlogName(String blogName);

 @Query("select b from BlogReadModel b where b.category=:category and b.timeStamp between :from and :to")
 List<BlogReadModel> getBlogsByDuration(
 @Param("category") String category,
 @Param("from") LocalDateTime from,
 @Param("to") LocalDateTime to);
void deleteByBlogNameAndAuthorName(String blogName, String authorName);
}
