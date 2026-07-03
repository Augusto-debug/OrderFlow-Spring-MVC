package com.orderflowspringmvc.auth.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record Session(UUID userId, LocalDateTime expiresAt) {
}
