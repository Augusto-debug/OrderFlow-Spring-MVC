package com.orderflowspringmvc.auth.dto;

import com.orderflowspringmvc.auth.model.Role;

public record RegisterRequest(String name, String email, String password, Role role) {
}
