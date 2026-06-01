
package com.blog.user.service.impl;

import com.blog.user.dto.UserDto;
import com.blog.user.dto.UserRegisterResponse;
import com.blog.user.entity.User;
import com.blog.user.repository.UserRepository;
import com.blog.user.security.JwtUtils;
import com.blog.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

 private final UserRepository repository;
 private final JwtUtils jwtUtils;

 @Override
 public UserRegisterResponse register(UserDto dto){

  User user = User.builder()
   .username(dto.getUsername())
   .email(dto.getEmail())
   .password(dto.getPassword())
   .build();
  
  repository.save(user);

  return UserRegisterResponse
		  .builder()
		  .email(dto.getEmail())
		  .userName(dto.getUsername())
		  .message("User registered successfully")
		  .token(jwtUtils.generateToken(dto.getUsername()))
		  .build();
 }
}
