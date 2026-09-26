package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.UserRequest;
import com.klef.soa.sdp.dto.UserResponse;
import com.klef.soa.sdp.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping("/user")
@SecurityRequirement(name = "bearerAuth")
public class UserController
{
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public ResponseEntity<String> home()
    {
        return ResponseEntity.ok(
                "HungryKart User Service is working");
    }

    @GetMapping("/test")
    public ResponseEntity<String> test()
    {
        return ResponseEntity.ok(
                "HungryKart User Service is working");
    }

    @PostMapping("/add")
    public ResponseEntity<UserResponse> saveUser(
            @Valid @RequestBody UserRequest request)
    {
        return new ResponseEntity<>(
                userService.saveUser(request),
                HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> userLogin(
            @Valid @RequestBody LoginRequest request)
    {
        return ResponseEntity.ok(
                userService.userLogin(request));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN') or hasAuthority('ROLE_MANAGER')")
    @GetMapping("/displayall")
    public ResponseEntity<List<UserResponse>> getAllUsers()
    {
        return ResponseEntity.ok(
                userService.getAllUsers());
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_USER')")
    @GetMapping("/display/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(
                userService.getUserById(id));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN') or hasAuthority('ROLE_MANAGER') or hasAuthority('ROLE_USER')")
    @PutMapping("/update/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request)
    {
        return ResponseEntity.ok(
                userService.updateUser(id, request));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id)
    {
        userService.deleteUser(id);

        return ResponseEntity.ok(
                "User deleted successfully.");
    }
}