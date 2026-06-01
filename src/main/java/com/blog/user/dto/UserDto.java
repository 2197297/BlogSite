
package com.blog.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserDto {

 @NotBlank(message="Username required")
 private String username;

 @Email(message="Invalid email")
 private String email;

 @Pattern(
 regexp="^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$",
 message="Password must be alphanumeric and minimum 8 chars")
 private String password;
}
