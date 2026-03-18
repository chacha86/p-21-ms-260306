package com.back.user;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public SiteUser create(String username, String email, String password) {
        SiteUser user = new SiteUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setCreateDate(LocalDateTime.now());
        return userRepository.save(user);
    }

    public SiteUser getUser(String username) {
        Optional<SiteUser> optionalUser = userRepository.findByUsername(username);
        return optionalUser.orElseThrow(() -> new RuntimeException("user not found"));
    }
}

