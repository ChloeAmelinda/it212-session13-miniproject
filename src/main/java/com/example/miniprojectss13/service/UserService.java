package com.example.miniprojectss13.service;

import com.example.miniprojectss13.dto.UserResponse;
import com.example.miniprojectss13.entity.Role;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.exception.BadRequestException;
import com.example.miniprojectss13.exception.ResourceNotFoundException;
import com.example.miniprojectss13.mapper.UserMapper;
import com.example.miniprojectss13.repository.RoleRepository;
import com.example.miniprojectss13.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Set<String> ALLOWED_ROLES = Set.of("ROLE_CUSTOMER", "ROLE_STAFF", "ROLE_MANAGER");

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAllWithRoles().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Transactional
    public UserResponse assignRole(Long userId, String requestedRoleName) {
        String roleName = normalizeRoleName(requestedRoleName);
        if (!ALLOWED_ROLES.contains(roleName)) {
            throw new BadRequestException("Role không hợp lệ: " + requestedRoleName);
        }

        User user = userRepository.findByIdWithRoles(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy user ID: " + userId));

        Role role = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new ResourceNotFoundException("Role chưa được khởi tạo: " + roleName));

        user.getRoles().add(role);
        return userMapper.toResponse(user);
    }

    private String normalizeRoleName(String roleName) {
        String normalized = roleName.trim().toUpperCase();
        return normalized.startsWith("ROLE_") ? normalized : "ROLE_" + normalized;
    }
}
