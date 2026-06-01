
package com.blog.user.controller;

import com.blog.user.dto.UserDto;
import com.blog.user.dto.UserRegisterResponse;
import com.blog.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1.0/blogsite/user")
@RequiredArgsConstructor
public class UserController {

 private final UserService service; 

 @PostMapping("/register")
 public UserRegisterResponse register(@Valid @RequestBody UserDto dto){
  return service.register(dto);
 }
}
