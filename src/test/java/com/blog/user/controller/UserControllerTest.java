
package com.blog.user.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.blog.user.dto.UserDto;
import com.blog.user.dto.UserRegisterResponse;
import com.blog.user.security.JwtUtils;
import com.blog.user.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = UserController.class,
excludeAutoConfiguration = {
		SecurityAutoConfiguration.class,
		UserDetailsServiceAutoConfiguration.class
})

public class UserControllerTest {

@Autowired
private MockMvc mockMvc;
@MockBean
JwtUtils jwtUtils;
@Autowired
private ObjectMapper objectMapper;

@MockBean
UserService userService;
private UserDto userDto;
private UserRegisterResponse userRegisterResponse;

@BeforeEach
void setUp() {
	userDto = new UserDto();
	userDto.setUsername("Rohan");
	userDto.setPassword("rohan1234");
	userDto.setEmail("rohan@gmail.com");
	
	userRegisterResponse = UserRegisterResponse
			  .builder()
			  .email(userDto.getEmail())
			  .userName(userDto.getUsername())
			  .message("User registered successfully")
			  .token("mocked-token")
			  .build();
}

 @Test
 void register_UserAndReturnResponse() throws JsonProcessingException, Exception {
	 when(userService.register(userDto)).thenReturn(userRegisterResponse);
	 mockMvc.perform(post("/api/v1.0/blogsite/user/register")
			 .contentType(MediaType.APPLICATION_JSON)
			 .content(objectMapper.writeValueAsString(userDto)))
			 .andExpect(status().isOk())
			 .andExpect(jsonPath("$.username").value("Rohan"))
	         .andExpect(jsonPath("$.email").value("rohan@gmail.com"));
 }
}
