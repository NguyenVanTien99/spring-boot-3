package com.spring_boot_tranning.identify_service.controller;

import com.spring_boot_tranning.identify_service.dto.request.ApiResponse;
import com.spring_boot_tranning.identify_service.dto.request.UserCreationRequest;
import com.spring_boot_tranning.identify_service.dto.request.UserUpdateRequest;
import com.spring_boot_tranning.identify_service.entity.User;
import com.spring_boot_tranning.identify_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest userCreationRequest) {

        ApiResponse<User> apiResponse = new ApiResponse<>();

        apiResponse.setResult(userService.createUser(userCreationRequest));

        return apiResponse;
    }

    @GetMapping
    List<User> getUsers() {
        return userService.findAll();
    }

    @GetMapping("/{userId}")
    User getUsersById(@PathVariable("userId") String userId) {
        return userService.findById(userId);
    }

    @PutMapping("/{userId}")
    User updateUser(@RequestBody UserUpdateRequest userUpdateRequest, @PathVariable("userId") String userId) {
        return userService.updateUser(userId, userUpdateRequest);
    }

    @DeleteMapping("/{userId}")
    void deleteUser(@PathVariable("userId") String userId) {
        userService.deleteUser(userId);
    }
}
