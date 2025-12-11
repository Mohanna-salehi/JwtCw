package ir.intellij.jwtcw.service.impl;

import ir.intellij.jwtcw.dto.AuthRequest;
import ir.intellij.jwtcw.dto.AuthResponse;
import ir.intellij.jwtcw.dto.RegisterRequest;
import ir.intellij.jwtcw.model.Role;
import ir.intellij.jwtcw.model.User;
import ir.intellij.jwtcw.repository.UserRepository;
import ir.intellij.jwtcw.service.UserService;
import ir.intellij.jwtcw.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;


    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public User register(RegisterRequest request){
        if(userRepository.existsByUsername(request.getUsername())){
            throw new IllegalArgumentException("username is already available");
        }
        User user = new User();
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole()));
        user.setUsername(request.getUsername());
        return userRepository.save(user);
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword());
        authenticationManager.authenticate(token);
        User byUsername = userRepository.findByUsername(request.getUsername());
        String tokenStr = jwtUtil.generateToken(byUsername.getUsername(), byUsername.getRole());

        return new AuthResponse(tokenStr);
    }


    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User save(User entity) {
        return userRepository.save(entity);
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return userRepository.findById(aLong);
    }

    @Override
    public void deleteById(Long aLong) {
        Optional<User>  found = userRepository.findById(aLong);
        if (found.isPresent()) userRepository.deleteById(aLong);
        else {
            throw new RuntimeException("user id is not found");
        }

    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(User entity, Long aLong) {
        Optional<User>  found = userRepository.findById(aLong);
        if (found.isPresent()) {
            found.get().setUsername(entity.getUsername());
            found.get().setPassword(entity.getPassword());
            found.get().setRole(entity.getRole());
            return userRepository.save(found.get());
        }
        else {
            throw new RuntimeException("user id is not found");
        }
    }
}
