package org.kariioke.leaderboard.controller;

import jakarta.validation.Valid;
import org.kariioke.leaderboard.dto.LoginRequest;
import org.kariioke.leaderboard.dto.LoginResponse;
import org.kariioke.leaderboard.dto.RegisterRequest;
import org.kariioke.leaderboard.entity.User;
import org.kariioke.leaderboard.security.JwtUtils;
import org.kariioke.leaderboard.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    public AuthController(UserService userService, JwtUtils jwtUtils) {
        this.userService = userService;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping(value = "/register", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public LoginResponse register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request.getUsername(), request.getPassword());
        return new LoginResponse(jwtUtils.generateToken(user.getUsername()));
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        User user = userService.authenticate(request.getUsername(), request.getPassword());
        return new LoginResponse(jwtUtils.generateToken(user.getUsername()));
    }
}
