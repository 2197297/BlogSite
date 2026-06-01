
package com.blog.factory;

import com.blog.dto.BlogDto;
import com.blog.entity.BlogReadModel;

public class BlogFactory {

 public static BlogReadModel create(BlogDto dto){

  return BlogReadModel.builder()
   .blogName(dto.getBlogName())
   .category(dto.getCategory())
   .article(dto.getArticle())
   .authorName(dto.getAuthorName())
   .authorEmail(dto.getAuthorEmail())
   .build();
 }
}
