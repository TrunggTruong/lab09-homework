// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.service;

import com.example.securecustomerapi.dto.ChangePasswordDTO;
import com.example.securecustomerapi.dto.LoginRequestDTO;
import com.example.securecustomerapi.dto.LoginResponseDTO;
import com.example.securecustomerapi.dto.RefreshTokenDTO;
import com.example.securecustomerapi.dto.RegisterRequestDTO;
import com.example.securecustomerapi.dto.UpdateProfileDTO;
import com.example.securecustomerapi.dto.UserResponseDTO;
import com.example.securecustomerapi.entity.RefreshToken;
import com.example.securecustomerapi.entity.Role;
import com.example.securecustomerapi.entity.User;
import com.example.securecustomerapi.exception.DuplicateResourceException;
import com.example.securecustomerapi.exception.ResourceNotFoundException;
import com.example.securecustomerapi.repository.RefreshTokenRepository;
import com.example.securecustomerapi.repository.UserRepository;
import com.example.securecustomerapi.security.JwtTokenProvider;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
   @Autowired
   private UserRepository userRepository;
   @Autowired
   private PasswordEncoder passwordEncoder;
   @Autowired
   private AuthenticationManager authenticationManager;
   @Autowired
   private JwtTokenProvider tokenProvider;
   @Autowired
   private RefreshTokenRepository refreshTokenRepository;
   @Autowired
   private CustomUserDetailsService customUserDetailsService;

   public UserServiceImpl() {
   }

   public UserResponseDTO register(RegisterRequestDTO registerRequest) {
      if (this.userRepository.existsByUsername(registerRequest.getUsername())) {
         throw new DuplicateResourceException("Username already exists");
      } else if (this.userRepository.existsByEmail(registerRequest.getEmail())) {
         throw new DuplicateResourceException("Email already exists");
      } else {
         User user = new User();
         user.setUsername(registerRequest.getUsername());
         user.setEmail(registerRequest.getEmail());
         user.setPassword(this.passwordEncoder.encode(registerRequest.getPassword()));
         user.setFullName(registerRequest.getFullName());
         user.setRole(Role.ROLE_USER);
         user.setIsActive(true);
         User savedUser = (User)this.userRepository.save(user);
         return this.convertToDTO(savedUser);
      }
   }

   public UserResponseDTO getCurrentUser(String username) {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      return this.convertToDTO(user);
   }

   private UserResponseDTO convertToDTO(User user) {
      String roleName = "ROLE_USER";
      if (user.getRole() != null) {
         roleName = user.getRole().name();
      }

      return new UserResponseDTO(user.getId(), user.getUsername(), user.getEmail(), user.getFullName(), roleName, user.getIsActive(), user.getCreatedAt());
   }

   public void changePassword(String username, ChangePasswordDTO dto) {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      if (!this.passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
         throw new RuntimeException("Current password is incorrect");
      } else if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
         throw new RuntimeException("New password and confirm password do not match");
      } else {
         user.setPassword(this.passwordEncoder.encode(dto.getNewPassword()));
         this.userRepository.save(user);
      }
   }

   @Transactional
   public String forgotPassword(String email) {
      User user = (User)this.userRepository.findByEmail(email).orElseThrow(() -> {
         return new RuntimeException("User not found with email: " + email);
      });
      String token = UUID.randomUUID().toString();
      user.setResetToken(token);
      user.setResetTokenExpiry(LocalDateTime.now().plusHours(1L));
      this.userRepository.saveAndFlush(user);
      return token;
   }

   public void resetPassword(String token, String newPassword) {
      User user = (User)this.userRepository.findByResetToken(token).orElseThrow(() -> {
         return new RuntimeException("Invalid reset token");
      });
      if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
         throw new RuntimeException("Reset token has expired");
      } else {
         user.setPassword(this.passwordEncoder.encode(newPassword));
         user.setResetToken((String)null);
         user.setResetTokenExpiry((LocalDateTime)null);
         this.userRepository.save(user);
      }
   }

   public UserResponseDTO getUserProfile(String username) {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      UserResponseDTO dto = new UserResponseDTO();
      dto.setId(user.getId());
      dto.setUsername(user.getUsername());
      dto.setEmail(user.getEmail());
      dto.setFullName(user.getFullName());
      dto.setIsActive(user.getIsActive() != null ? user.getIsActive() : true);
      dto.setCreatedAt(user.getCreatedAt());
      if (user.getRole() != null) {
         dto.setRole(user.getRole().name());
      } else {
         dto.setRole("ROLE_USER");
      }

      return dto;
   }

   public UserResponseDTO updateProfile(String username, UpdateProfileDTO dto) {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      user.setFullName(dto.getFullName());
      user.setEmail(dto.getEmail());
      User updatedUser = (User)this.userRepository.saveAndFlush(user);
      return new UserResponseDTO(updatedUser.getId(), updatedUser.getUsername(), updatedUser.getEmail(), updatedUser.getFullName(), updatedUser.getRole().name());
   }

   public void deleteAccount(String username, String password) {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      if (!this.passwordEncoder.matches(password, user.getPassword())) {
         throw new RuntimeException("Incorrect password");
      } else {
         user.setIsActive(false);
         this.userRepository.saveAndFlush(user);
      }
   }

   public List<UserResponseDTO> getAllUsers() {
      return (List)this.userRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
   }

   public UserResponseDTO updateUserRole(Long id, String newRoleStr) {
      User user = (User)this.userRepository.findById(id).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });

      try {
         Role newRole = Role.valueOf(newRoleStr);
         user.setRole(newRole);
         User updatedUser = (User)this.userRepository.save(user);
         return this.convertToDTO(updatedUser);
      } catch (IllegalArgumentException var6) {
         throw new RuntimeException("Invalid role: " + newRoleStr + ". Allowed: ROLE_USER, ROLE_ADMIN");
      }
   }

   public UserResponseDTO toggleUserStatus(Long id) {
      User user = (User)this.userRepository.findById(id).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      user.setIsActive(!user.getIsActive());
      User updatedUser = (User)this.userRepository.save(user);
      return this.convertToDTO(updatedUser);
   }

   public LoginResponseDTO login(LoginRequestDTO loginRequest) {
      Authentication authentication = this.authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
      SecurityContextHolder.getContext().setAuthentication(authentication);
      String jwt = this.tokenProvider.generateToken(authentication);
      User user = (User)this.userRepository.findByUsername(loginRequest.getUsername()).orElseThrow(() -> {
         return new ResourceNotFoundException("User not found");
      });
      RefreshToken refreshToken = this.createRefreshToken(user);
      return new LoginResponseDTO(jwt, refreshToken.getToken(), user.getUsername(), user.getEmail(), user.getRole().name());
   }

   private RefreshToken createRefreshToken(User user) {
      RefreshToken refreshToken = (RefreshToken)this.refreshTokenRepository.findByUser(user).orElse(new RefreshToken());
      refreshToken.setUser(user);
      refreshToken.setToken(UUID.randomUUID().toString());
      refreshToken.setExpiryDate(LocalDateTime.now().plusDays(7L));
      return (RefreshToken)this.refreshTokenRepository.save(refreshToken);
   }

   public LoginResponseDTO refreshAccessToken(RefreshTokenDTO refreshTokenDTO) {
      RefreshToken token = (RefreshToken)this.refreshTokenRepository.findByToken(refreshTokenDTO.getRefreshToken()).orElseThrow(() -> {
         return new RuntimeException("Refresh Token not found!");
      });
      if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
         this.refreshTokenRepository.delete(token);
         throw new RuntimeException("Refresh token was expired. Please make a new signin request");
      } else {
         User user = token.getUser();
         UserDetails userDetails = this.customUserDetailsService.loadUserByUsername(user.getUsername());
         Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, (Object)null, userDetails.getAuthorities());
         String newAccessToken = this.tokenProvider.generateToken(authentication);
         return new LoginResponseDTO(newAccessToken, token.getToken(), user.getUsername(), user.getEmail(), user.getRole().name());
      }
   }
}
