package com.exploring.demo.service;

import com.exploring.demo.dto.UserDTO;
import com.exploring.demo.models.User;

import java.util.List;

public interface UserService {
    void updateUserRole(Long userId, String roleName);

    List<User> getAllUsers();

    UserDTO getUserById(Long id);
}
