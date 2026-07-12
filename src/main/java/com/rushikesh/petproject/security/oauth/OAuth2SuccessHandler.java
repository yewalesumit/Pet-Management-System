package com.rushikesh.petproject.security.oauth;

import com.rushikesh.petproject.entity.Role;
import com.rushikesh.petproject.entity.User;
import com.rushikesh.petproject.repository.UserRepository;
import com.rushikesh.petproject.security.JwtUtil;
import com.rushikesh.petproject.service.CustomUserDetailsService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserRepository userRepository;
    @Autowired private CustomUserDetailsService userDetailsService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        // Find or create user
        User user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setUsername(name);
                    newUser.setPassword("GOOGLE_USER");
                    newUser.setRoles(Set.of(Role.ROLE_USER)); // Default role
                    return userRepository.save(newUser);
                });

        // Load UserDetails to include roles
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

        // Generate JWT with roles
        String token = jwtUtil.generateToken(userDetails);

        // Return token as JSON
        response.setContentType("application/json");
        response.getWriter().write("{\"token\": \"" + token + "\"}");
    }
}
