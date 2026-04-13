//package com.backapi.tour_backapi.security;
//
//import com.backapi.tour_backapi.entity.User;
//import com.backapi.tour_backapi.enums.AuthProvider;
//import com.backapi.tour_backapi.enums.UserRole;
//import com.backapi.tour_backapi.enums.UserStatus;
//import com.backapi.tour_backapi.repository.UserRepository;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
//@Component
//@RequiredArgsConstructor
//public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {
//
//    private final JwtService jwtService;
//    private final UserRepository userRepository;
//
//    @Override
//    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
//                                        Authentication authentication) throws IOException, ServletException {
//        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken) authentication;
//        OAuth2User oAuth2User = oauthToken.getPrincipal();
//
//        String email = oAuth2User.getAttribute("email");
//        String registrationId = oauthToken.getAuthorizedClientRegistrationId(); // google or facebook
//
//        User user = userRepository.findByEmail(email).orElseGet(() -> {
//            // New user via OAuth -> default Tourist
//            Tourist newTourist = new Tourist();
//            newTourist.setEmail(email);
//            // newTourist.setPassword(null);
//            newTourist.setProvider(registrationId.equalsIgnoreCase("google") ? AuthProvider.GOOGLE : AuthProvider.FACEBOOK);
//            newTourist.setProviderId(oAuth2User.getName());
//            newTourist.setRole(UserRole.TOURIST);
//            newTourist.setStatus(UserStatus.PENDING);
//            return userRepository.save(newTourist);
//        });
//
//        CustomUserDetails userDetails = new CustomUserDetails(user, oAuth2User.getAttributes());
//        String jwt = jwtService.generateToken(userDetails);
//
//        // Redirect to frontend with token
//        response.sendRedirect("http://localhost:3000/oauth2/redirect?token=" + jwt);
//    }
//}
