package com.orderflowspringmvc.auth.dto;

public record AuthResponse(String accessToken, String tokenType, long expiresIn) {
}
