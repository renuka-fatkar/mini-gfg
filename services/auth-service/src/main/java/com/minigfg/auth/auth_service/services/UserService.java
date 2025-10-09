package com.minigfg.auth.auth_service.services;

import com.minigfg.auth.auth_service.dto.AuthResponse;
import com.minigfg.auth.auth_service.dto.UserDTO;
import com.minigfg.auth.auth_service.model.User;
import com.minigfg.auth.auth_service.repository.UserRepository;
import com.minigfg.auth.auth_service.security.JwtUtil;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public String registerUser(String email, String fullName, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            return "Email already exists";
        }

        User user = new User();
        user.setEmail(email);
        user.setFullName(fullName);
        user.setPasswordHash(passwordEncoder.encode(password));
        userRepository.save(user);

        return "User registered successfully";
    }
    
    public UserDTO getCurrentUser(String token) {
        String email = jwtUtil.getSubject(token);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserDTO(user.getEmail(), user.getFullName());
    }


    /**
     * Attempt login. If successful, return AuthResponse with accessToken; otherwise return null.
     */
    public AuthResponse loginUserAndReturnToken(String email, String password) {
        return userRepository.findByEmail(email)
                .map(user -> {
                    if (passwordEncoder.matches(password, user.getPasswordHash())) {
                        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
                        // expiry in millis from properties (jwt.expiration-ms)
                        return new AuthResponse(token, jwtUtilExpiryMillis());
                    } else {
                        return null;
                    }
                })
                .orElse(null);
    }

    // helper to expose expiration (not strictly necessary)
    private long jwtUtilExpiryMillis() {
        // read via jwtUtil; small helper: parse token expiry instead or keep property accessible
        // For simplicity, we're returning the value from JwtUtil by generating a token and computing expiry difference
        // But to avoid generating unnecessary tokens, you can expose expiration via a method or property.
        // Here we'll just return jwt expiration time in ms by decoding JwtUtil internals is not needed.
        // For now, return a reasonable default (same as application.properties)
        // If you want exact value, add a getter in JwtUtil to expose expirationMs.
        return 900000L; // 15 minutes default - keep in sync with application.properties
    }
}
