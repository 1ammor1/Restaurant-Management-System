package com.example.restaurant.service.impl;

import com.example.restaurant.dto.auth.AuthResponse;
import com.example.restaurant.dto.auth.LoginRequest;
import com.example.restaurant.dto.auth.RegisterRequest;
import com.example.restaurant.exception.BusinessException;
import com.example.restaurant.model.Role;
import com.example.restaurant.model.RoleCode;
import com.example.restaurant.model.User;
import com.example.restaurant.repo.RoleRepo;
import com.example.restaurant.repo.UserRepo;
import com.example.restaurant.security.JwtUtil;
import com.example.restaurant.service.AuthService;
import com.example.restaurant.service.CustomUserDetailsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Locale;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final AuthenticationManager authManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final MessageSource messageSource;

    public AuthServiceImpl(
            AuthenticationManager authManager,
            CustomUserDetailsService userDetailsService,
            JwtUtil jwtUtil,
            UserRepo userRepo,
            RoleRepo roleRepo,
            PasswordEncoder passwordEncoder,
            MessageSource messageSource
    ) {
        this.authManager = authManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
        this.messageSource = messageSource;
    }

    @Override
    public ResponseEntity<AuthResponse> register(RegisterRequest request) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            if (userRepo.findByUsername(request.getUsername()).isPresent()) {
                String message = messageSource.getMessage("username.exists", null, locale);
                return ResponseEntity.badRequest().body(new AuthResponse(message, null));
            }

            Role userRole = roleRepo.findByCode(RoleCode.USER)
                    .orElseThrow(() -> new BusinessException("default.role.not.found"));

            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRoles(Set.of(userRole));

            userRepo.save(user);

            String message = messageSource.getMessage("signup.success", null, locale);
            return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(message, null));
        } catch (BusinessException e) {
            String message = messageSource.getMessage(e.getMessageKey(), e.getArgs(), locale);
            return ResponseEntity.badRequest().body(new AuthResponse(message, null));
        } catch (Exception e) {
            String message = messageSource.getMessage("registration.failed", null, locale);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new AuthResponse(message, null));
        }
    }

    @Override
    public ResponseEntity<AuthResponse> login(LoginRequest request) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
            String jwt = jwtUtil.generateToken(userDetails);

            return ResponseEntity.ok(new AuthResponse(null, jwt));
        } catch (BadCredentialsException e) {
            String message = messageSource.getMessage("invalid.credentials", null, locale);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthResponse(message, null));
        } catch (Exception e) {
            String message = messageSource.getMessage("login.failed", null, locale);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new AuthResponse(message, null));
        }
    }
}


