package com.hz.restaurantmanagement.service;

import com.hz.restaurantmanagement.dto.UserCreateDTO;
import com.hz.restaurantmanagement.model.User;
import com.hz.restaurantmanagement.model.UserType;
import com.hz.restaurantmanagement.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class UserServiceTest {

    @Test
    void createUser_savesAndReturns() {
        UserRepository repo = Mockito.mock(UserRepository.class);
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        UserService service = new UserService(repo, encoder);

        UserCreateDTO dto = new UserCreateDTO();
        dto.setName("Test");
        dto.setEmail("t@example.com");
        dto.setLogin("test");
        dto.setPassword("pass");
        dto.setUserType("CLIENTE");

        Mockito.when(repo.findByEmail(dto.getEmail())).thenReturn(Optional.empty());
        Mockito.when(repo.findByLogin(dto.getLogin())).thenReturn(Optional.empty());
        Mockito.when(repo.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        var res = service.create(dto);
        assertEquals("Test", res.getName());
        assertEquals("t@example.com", res.getEmail());
        assertEquals("test", res.getLogin());
        assertNotNull(res.getLastModified());
    }
}
