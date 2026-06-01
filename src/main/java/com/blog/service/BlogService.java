
package com.blog.service;

import com.blog.dto.BlogDto;
import com.blog.dto.BlogResponseDto;
import com.blog.entity.BlogReadModel;
import java.time.LocalDateTime;
import java.util.List;

public interface BlogService {

 BlogResponseDto addBlog(BlogDto dto, String blogName);

 List<BlogReadModel> getBlogsByCategory(String category);

 List<BlogReadModel> getAllBlogs();

 List<BlogReadModel> getBlogsByDuration(String category, LocalDateTime durationFromRange, LocalDateTime durationToRange);

 Object deleteByBlogName(String blogName, String autherName);

}
