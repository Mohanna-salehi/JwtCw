package ir.intellij.jwtcw.controller;

import ir.intellij.jwtcw.dto.AuthRequest;
import ir.intellij.jwtcw.dto.AuthResponse;
import ir.intellij.jwtcw.dto.RegisterRequest;
import ir.intellij.jwtcw.model.Post;
import ir.intellij.jwtcw.model.User;
import ir.intellij.jwtcw.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;


    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        User register = userService.register(request);
        return ResponseEntity.ok(register);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request){
        AuthResponse login = userService.login(request);
        return ResponseEntity.ok(login);
    }


}


