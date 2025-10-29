package com.hz.restaurantmanagement.service;

import com.hz.restaurantmanagement.dto.*;
import com.hz.restaurantmanagement.model.*;
import com.hz.restaurantmanagement.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, BCryptPasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO create(UserCreateDTO dto) {
        repo.findByEmail(dto.getEmail()).ifPresent(u -> { throw new DataIntegrityViolationException("E-mail já cadastrado"); });
        repo.findByLogin(dto.getLogin()).ifPresent(u -> { throw new DataIntegrityViolationException("Login já cadastrado"); });

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setLogin(dto.getLogin());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setUserType(UserType.valueOf(dto.getUserType()));

        if (dto.getAddress() != null) {
            Address a = new Address();
            a.setStreet(dto.getAddress().getStreet());
            a.setNumber(dto.getAddress().getNumber());
            a.setCity(dto.getAddress().getCity());
            a.setZip(dto.getAddress().getZip());
            user.setAddress(a);
        }

        User saved = repo.save(user);
        return toResponse(saved);
    }

    @Transactional
    public UserResponseDTO update(Long id, UserUpdateDTO dto) {
        User user = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        if (dto.getEmail() != null && !dto.getEmail().equals(user.getEmail())) {
            repo.findByEmail(dto.getEmail()).ifPresent(u -> { throw new DataIntegrityViolationException("E-mail já cadastrado"); });
            user.setEmail(dto.getEmail());
        }
        user.setName(dto.getName());
        if (dto.getAddress() != null) {
            Address a = user.getAddress() != null ? user.getAddress() : new Address();
            a.setStreet(dto.getAddress().getStreet());
            a.setNumber(dto.getAddress().getNumber());
            a.setCity(dto.getAddress().getCity());
            a.setZip(dto.getAddress().getZip());
            user.setAddress(a);
        }
        User saved = repo.save(user);
        return toResponse(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        repo.deleteById(id);
    }

    public List<UserResponseDTO> findByName(String name) {
        return repo.findByNameContainingIgnoreCase(name == null ? "" : name)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public void updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = repo.findById(userId).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        if (!passwordEncoder.matches(oldPassword, user.getPasswordHash())) {
            throw new IllegalArgumentException("Senha atual incorreta");
        }
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        repo.save(user);
    }

    public LoginResponseDTO validateLogin(String login, String password) {
        var opt = repo.findByLogin(login);
        if (opt.isEmpty()) return null;
        User u = opt.get();
        if (!passwordEncoder.matches(password, u.getPasswordHash())) return null;
        return new LoginResponseDTO("Login válido", u.getId(), u.getUserType().name());
    }

    private UserResponseDTO toResponse(User user) {
        UserResponseDTO out = new UserResponseDTO();
        out.setId(user.getId());
        out.setName(user.getName());
        out.setEmail(user.getEmail());
        out.setLogin(user.getLogin());
        out.setUserType(user.getUserType().name());
        if (user.getAddress() != null) {
            AddressDTO ad = new AddressDTO();
            ad.setStreet(user.getAddress().getStreet());
            ad.setNumber(user.getAddress().getNumber());
            ad.setCity(user.getAddress().getCity());
            ad.setZip(user.getAddress().getZip());
            out.setAddress(ad);
        }
        out.setLastModified(user.getLastModified());
        return out;
    }
}
