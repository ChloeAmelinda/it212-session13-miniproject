package com.example.miniprojectss13.service;

import com.example.miniprojectss13.dto.AuthResponse;
import com.example.miniprojectss13.dto.LoginRequest;
import com.example.miniprojectss13.dto.RegisterRequest;
import com.example.miniprojectss13.entity.Role;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.exception.BadRequestException;
import com.example.miniprojectss13.mapper.UserMapper;
import com.example.miniprojectss13.repository.RoleRepository;
import com.example.miniprojectss13.repository.UserRepository;
import com.example.miniprojectss13.security.JwtService;
import com.example.miniprojectss13.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final String ROLE_CUSTOMER = "ROLE_CUSTOMER";

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã được sử dụng");
        }

        Role customerRole = roleRepository.findByRoleName(ROLE_CUSTOMER)
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .roleName(ROLE_CUSTOMER)
                        .description("Khách hàng")
                        .build()));

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .status("ACTIVE")
                .build();
        user.getRoles().add(customerRole);

        User savedUser = userRepository.save(user);
        String token = jwtService.generateToken(UserPrincipal.from(savedUser));
        return new AuthResponse("Bearer", token, userMapper.toResponse(savedUser));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmailWithRoles(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Không tìm thấy user"));
        String token = jwtService.generateToken(UserPrincipal.from(user));
        return new AuthResponse("Bearer", token, userMapper.toResponse(user));
    }
}
