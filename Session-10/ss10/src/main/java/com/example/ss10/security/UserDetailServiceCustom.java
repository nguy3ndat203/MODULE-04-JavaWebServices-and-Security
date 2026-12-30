package com.example.ss10.security;

import com.example.ss10.model.User;
import com.example.ss10.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailServiceCustom implements UserDetailsService {

  private final UserRepository userRepository;

  public UserDetailServiceCustom(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng: " + username));

    // Chuyển đổi role (VD: "USER" -> "ROLE_USER")
    String roleName = user.getRole().startsWith("ROLE_")
        ? user.getRole()
        : "ROLE_" + user.getRole();
    List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(roleName));

    return new UserPrincipal(user, authorities);
  }
}
