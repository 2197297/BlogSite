
package com.blog.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.blog.user.dto.UserDto;
import com.blog.user.dto.UserRegisterResponse;
import com.blog.user.entity.User;
import com.blog.user.repository.UserRepository;
import com.blog.user.security.JwtUtils;
import com.blog.user.service.impl.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

@Mock
UserRepository userRepository;

@Mock
JwtUtils jwtUtils;

@InjectMocks
UserServiceImpl userServiceImpl;

private String mockToken;
private UserDto userDto;

@BeforeEach
void setUp() {
	userDto = new UserDto();
	userDto.setUsername("Rohan");
	userDto.setPassword("rohan1234");
	userDto.setEmail("rohan@gmail.com");
	mockToken = "mocked-jwt-token-xyz";
}

 @Test
 void register_saveUserAndReturnResponse() {
	 when(jwtUtils.generateToken("Rohan")).thenReturn(mockToken);
	 when(userRepository.save(any(User.class))).thenAnswer(innovacation -> innovacation.getArgument(0));
	 UserRegisterResponse response = userServiceImpl.register(userDto);
	 
	 assertNotNull(response, "response should not null");
	 assertEquals("Rohan",response.getUserName());
	 assertEquals("rohan@gmail.com",response.getEmail());
	 assertEquals("mocked-jwt-token-xyz",response.getToken());
     verify(userRepository, times(1)).save(any(User.class));
     verify(jwtUtils, times(1)).generateToken("Rohan");
 }
}
