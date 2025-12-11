package ir.intellij.jwtcw.service;

import ir.intellij.jwtcw.dto.AuthRequest;
import ir.intellij.jwtcw.dto.AuthResponse;
import ir.intellij.jwtcw.dto.RegisterRequest;
import ir.intellij.jwtcw.model.User;

public interface UserService extends BaseService<User,Long> {
    User findByUsername(String username);
    User register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}
