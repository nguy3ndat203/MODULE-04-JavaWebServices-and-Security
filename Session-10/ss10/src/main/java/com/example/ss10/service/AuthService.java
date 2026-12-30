package com.example.ss10.service;

import com.example.ss10.dto.LoginRequest;
import com.example.ss10.dto.RegisterRequest;
import com.example.ss10.model.User;
import com.example.ss10.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  // Đăng ký tài khoản mới
  public User register(RegisterRequest dto) {
    if (userRepository.existsByUsername(dto.getUsername())) {
      throw new IllegalArgumentException("Username đã tồn tại");
    }

    User user = new User();
    user.setUsername(dto.getUsername());
    user.setFullName(dto.getFullName());
    user.setPassword(passwordEncoder.encode(dto.getPassword())); // Mã hóa BCrypt
    user.setRole("USER");
    user.setEnabled(true);

    return userRepository.save(user);
  }

  // Đăng nhập
  public User login(LoginRequest dto) {
    User user = userRepository.findByUsername(dto.getUsername()).orElse(null);

    if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
      throw new IllegalArgumentException("username or password incorrect");
    }

    return user;
  }
}
