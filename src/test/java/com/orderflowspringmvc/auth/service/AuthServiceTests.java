package com.orderflowspringmvc.auth.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.orderflowspringmvc.auth.dto.AuthResponse;
import com.orderflowspringmvc.auth.dto.LoginRequest;
import com.orderflowspringmvc.auth.dto.RegisterRequest;
import com.orderflowspringmvc.auth.dto.UserResponse;
import com.orderflowspringmvc.auth.model.Role;
import com.orderflowspringmvc.auth.repository.InMemoryUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

class AuthServiceTests {

    @Test
    void loginTokenCanBeUsedToGetCurrentUser() {
        AuthService service = new AuthService(new InMemoryUserRepository(), new BCryptPasswordEncoder());
        UserResponse registeredUser = service.register(new RegisterRequest(
                "Augusto",
                "augusto@email.com",
                "123456",
                Role.CUSTOMER
        ));

        AuthResponse auth = service.login(new LoginRequest("augusto@email.com", "123456"));
        UserResponse currentUser = service.me("Bearer " + auth.accessToken());

        assertThat(currentUser.id()).isEqualTo(registeredUser.id());
        assertThat(currentUser.email()).isEqualTo("augusto@email.com");
    }
}
