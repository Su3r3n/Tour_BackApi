//package com.backapi.tour_backapi.service;
//
//import com.backapi.tour_backapi.dto.AuthRequest;
//import com.backapi.tour_backapi.dto.AuthResponse;
//import com.backapi.tour_backapi.dto.RegisterRequest;
//import com.backapi.tour_backapi.entity.*;
//import com.backapi.tour_backapi.enums.AuthProvider;
//import com.backapi.tour_backapi.enums.UserStatus;
//import com.backapi.tour_backapi.repository.UserRepository;
//import com.backapi.tour_backapi.security.CustomUserDetails;
//import com.backapi.tour_backapi.security.JwtService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//    private final JwtService jwtService;
//    private final AuthenticationManager authenticationManager;
//
//    public AuthResponse register(RegisterRequest request) {
//        if (userRepository.existsByEmail(request.getEmail())) {
//            throw new RuntimeException("Email already in use");
//        }
//
//        User user = createUserEntityByRole(request);
//        user.setEmail(request.getEmail());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//        user.setRole(request.getRole());
//        user.setProvider(AuthProvider.LOCAL);
//        user.setStatus(UserStatus.PENDING); // Require moderation
//
//        userRepository.save(user);
//
//        // Generate token
//        CustomUserDetails userDetails = new CustomUserDetails(user);
//        String jwtToken = jwtService.generateToken(userDetails);
//
//        return new AuthResponse(jwtToken);
//    }
//
//    public AuthResponse login(AuthRequest request) {
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        request.getEmail(),
//                        request.getPassword()
//                )
//        );
//
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (user.getStatus() == UserStatus.BANNED || user.getStatus() == UserStatus.REJECTED) {
//            throw new RuntimeException("User account is disabled or rejected");
//        }
//
//        CustomUserDetails userDetails = new CustomUserDetails(user);
//        String jwtToken = jwtService.generateToken(userDetails);
//
//        return new AuthResponse(jwtToken);
//    }
//
//    private User createUserEntityByRole(RegisterRequest request) {
//        switch (request.getRole()) {
//            case DRIVER: return new Driver();
//            case LANDLORD: return new Landlord();
//            case GUIDE: return new Guide();
//            case TOURIST: return new Tourist();
//            case SELLER: return new Seller();
//            case MODERATOR: return new Moderator();
//            default: throw new IllegalArgumentException("Unknown role: " + request.getRole());
//        }
//    }
//}
