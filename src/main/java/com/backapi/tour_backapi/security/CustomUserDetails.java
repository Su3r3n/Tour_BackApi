//package com.backapi.tour_backapi.security;
//
//import com.backapi.tour_backapi.entity.User;
//import lombok.Getter;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//
//import java.util.Collection;
//import java.util.Collections;
//import java.util.Map;
//
//@Getter
//public class CustomUserDetails implements UserDetails, OAuth2User {
//
//    private final User user;
//    private final Map<String, Object> attributes;
//
//    public CustomUserDetails(User user) {
//        this.user = user;
//        this.attributes = null;
//    }
//
//    public CustomUserDetails(User user, Map<String, Object> attributes) {
//        this.user = user;
//        this.attributes = attributes;
//    }
//
//    @Override
//    public Map<String, Object> getAttributes() {
//        return attributes;
//    }
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//       return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
//    }
//
//    @Override
//    public String getPassword() {
//        return user.getPassword();
//    }
//
//    @Override
//    public String getUsername() {
//        return user.getEmail();
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return user.getStatus() != com.backapi.tour_backapi.enums.UserStatus.BANNED
//                && user.getStatus() != com.backapi.tour_backapi.enums.UserStatus.REJECTED;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        // You can use status to disable login for pending, but typically PENDING means
//        // they can't do actions but can login. Let's allow login for PENDING.
//        return true;
//    }
//
//    @Override
//    public String getName() {
//        return String.valueOf(user.getId());
//    }
//}
