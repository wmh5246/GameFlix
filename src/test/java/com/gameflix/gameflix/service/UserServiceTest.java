package com.gameflix.gameflix.service;

import com.gameflix.gameflix.dto.AuthRequest;
import com.gameflix.gameflix.dto.AuthResponse;
import com.gameflix.gameflix.model.User;
import com.gameflix.gameflix.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void registerUser_ShouldRegisterNewUser() {
        AuthRequest request =
                createRequest("testuser", "password123");

        when(userRepository.existsByUsername("testuser"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        AuthResponse response =
                userService.registerUser(request);

        assertEquals(
                "User registered successfully",
                response.getMessage()
        );

        ArgumentCaptor<User> userCaptor =
                ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(userCaptor.capture());

        User savedUser = userCaptor.getValue();

        assertEquals(
                "testuser",
                savedUser.getUsername()
        );

        assertEquals(
                "encodedPassword",
                savedUser.getPassword()
        );
    }

    @Test
    void registerUser_ShouldRejectExistingUsername() {
        AuthRequest request =
                createRequest("testuser", "password123");

        when(userRepository.existsByUsername("testuser"))
                .thenReturn(true);

        AuthResponse response =
                userService.registerUser(request);

        assertEquals(
                "Username already exists",
                response.getMessage()
        );

        verify(
                userRepository,
                never()
        ).save(any(User.class));

        verify(
                passwordEncoder,
                never()
        ).encode(anyString());
    }

    @Test
    void loginUser_ShouldReturnSuccess_WhenCredentialsMatch() {
        AuthRequest request =
                createRequest("testuser", "password123");

        User storedUser =
                new User("testuser", "encodedPassword");

        when(userRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(storedUser));

        when(passwordEncoder.matches(
                "password123",
                "encodedPassword"
        )).thenReturn(true);

        AuthResponse response =
                userService.loginUser(request);

        assertEquals(
                "Login successful",
                response.getMessage()
        );
    }

    private AuthRequest createRequest(
            String username,
            String password
    ) {
        AuthRequest request = new AuthRequest();
        request.setUsername(username);
        request.setPassword(password);
        return request;
    }
}