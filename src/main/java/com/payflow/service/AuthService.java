package com.payflow.service;

import com.payflow.dto.*;
        import com.payflow.entity.User;
import com.payflow.repository.UserRepository;
import com.payflow.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ApiResponse<String> register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            //throw new RuntimeException("Email already exists");
            return new ApiResponse<>(
                    false,
                    "Email already exists",
                    null
            );
        }



        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        //return "User registered successfully";
        return new ApiResponse<>(
                true,
                "User registered successfully",
                null
        );
    }


    public ApiResponse<AuthResponse> login(LoginRequest request) {

        String email = request.getEmail().trim(); // 🔥 IMPORTANT
        String password = request.getPassword().trim();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new ApiResponse<>(
                true,
                "Login successful",
                new AuthResponse(token)
        );
    }
}