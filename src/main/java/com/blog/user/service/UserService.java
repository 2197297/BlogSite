
package com.blog.user.service;

import com.blog.user.dto.UserDto;
import com.blog.user.dto.UserRegisterResponse;

public interface UserService {
	UserRegisterResponse register(UserDto dto);
}
