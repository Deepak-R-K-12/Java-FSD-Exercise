package com.slot.management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import jakarta.validation.Valid;

import com.slot.management.dto.UserResponse;
import com.slot.management.service.UserService;

@RestController 
@RequestMapping("api/users")
public class usercontroller {

    private final UserService userService;
    public usercontroller(UserService userService){
        this.userService=userService;
    }


    @GetMapping("/health")
    public String getHealth(){
        return "Server is running";
    }


    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid  @RequestBody UserDTO user){
        UserResponse userResponse =userService.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(messsage:"User registered successfully",userResponse));   
     }
    
    
    
}
