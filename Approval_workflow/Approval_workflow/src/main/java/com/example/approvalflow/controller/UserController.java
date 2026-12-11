package com.example.approvalflow.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.approvalflow.common.ApiResponse;
import com.example.approvalflow.dto.UserResponseDto;
import com.example.approvalflow.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ApiResponse<List<UserResponseDto>> findAll() {
        return ApiResponse.success("Users fetched", userService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponseDto> findById(@PathVariable String id) {
        return ApiResponse.success("User fetched", userService.findById(id));
    }

    @PatchMapping("/{id}/active")
    public ApiResponse<UserResponseDto> setActive(
            @PathVariable String id,
            @RequestBody Map<String, Boolean> body) {
        Boolean active = body.get("active");
        if (active == null) {
            throw new com.example.approvalflow.exception.BadRequestException("active is required");
        }
        return ApiResponse.success("User active state updated", userService.setActive(id, active));
    }
}
