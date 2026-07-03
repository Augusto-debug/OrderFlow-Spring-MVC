package com.orderflowspringmvc.auth.dto;

import com.orderflowspringmvc.auth.model.Role;
import com.orderflowspringmvc.auth.model.User;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Role role, LocalDateTime createdAt) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getCreatedAt());
    }
}
