package com.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter 
@Setter 
public class UserDTO {

    @NotBlank (message="first name is required")
    @Size(max=50,message="first name must not exceed 50 characters")
    private String firstname;

    @NotBlank (message="first name is required")
    @Size(max=50,message="first name must not exceed 50 characters")
    private String lastname;

    @NotBlank(message="Email is required")
    @Email(message="Enter a valid email")
    private String email;


    @NotBlank(message="Password is required")
    @Pattern (regexp = "^(0-9){10}$",message="Password must be 10 digit")
    private String password;


    
}
