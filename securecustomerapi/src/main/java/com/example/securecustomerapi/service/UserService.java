// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.service;

import com.example.securecustomerapi.dto.ChangePasswordDTO;
import com.example.securecustomerapi.dto.LoginRequestDTO;
import com.example.securecustomerapi.dto.LoginResponseDTO;
import com.example.securecustomerapi.dto.RefreshTokenDTO;
import com.example.securecustomerapi.dto.RegisterRequestDTO;
import com.example.securecustomerapi.dto.UpdateProfileDTO;
import com.example.securecustomerapi.dto.UserResponseDTO;
import java.util.List;

public interface UserService {
   LoginResponseDTO login(LoginRequestDTO loginRequest);

   UserResponseDTO register(RegisterRequestDTO registerRequest);

   UserResponseDTO getCurrentUser(String username);

   void changePassword(String username, ChangePasswordDTO changePasswordDTO);

   String forgotPassword(String email);

   void resetPassword(String token, String newPassword);

   UserResponseDTO getUserProfile(String username);

   UserResponseDTO updateProfile(String username, UpdateProfileDTO dto);

   void deleteAccount(String username, String password);

   List<UserResponseDTO> getAllUsers();

   UserResponseDTO updateUserRole(Long id, String newRole);

   UserResponseDTO toggleUserStatus(Long id);

   LoginResponseDTO refreshAccessToken(RefreshTokenDTO refreshTokenDTO);
}
