// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.controller;

import com.example.securecustomerapi.dto.ChangePasswordDTO;
import com.example.securecustomerapi.dto.ForgotPasswordDTO;
import com.example.securecustomerapi.dto.LoginRequestDTO;
import com.example.securecustomerapi.dto.LoginResponseDTO;
import com.example.securecustomerapi.dto.RefreshTokenDTO;
import com.example.securecustomerapi.dto.RegisterRequestDTO;
import com.example.securecustomerapi.dto.ResetPasswordDTO;
import com.example.securecustomerapi.dto.UserResponseDTO;
import com.example.securecustomerapi.service.UserService;
import jakarta.validation.Valid;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/auth"})
@CrossOrigin(
   origins = {"*"}
)
public class AuthController {
   @Autowired
   private UserService userService;

   public AuthController() {
   }

   @PostMapping({"/login"})
   public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO loginRequest) {
      LoginResponseDTO response = this.userService.login(loginRequest);
      return ResponseEntity.ok(response);
   }

   @PostMapping({"/register"})
   public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid RegisterRequestDTO registerRequest) {
      UserResponseDTO response = this.userService.register(registerRequest);
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
   }

   @GetMapping({"/me"})
   public ResponseEntity<UserResponseDTO> getCurrentUser() {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      String username = authentication.getName();
      UserResponseDTO user = this.userService.getCurrentUser(username);
      return ResponseEntity.ok(user);
   }

   @PostMapping({"/logout"})
   public ResponseEntity<Map<String, String>> logout() {
      Map<String, String> response = new HashMap();
      response.put("message", "Logged out successfully. Please remove token from client.");
      return ResponseEntity.ok(response);
   }

   @PutMapping({"/change-password"})
   public ResponseEntity<?> changePassword(@RequestBody @Valid ChangePasswordDTO dto) {
      try {
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         String currentUsername = authentication.getName();
         this.userService.changePassword(currentUsername, dto);
         return ResponseEntity.ok(Collections.singletonMap("message", "Password changed successfully"));
      } catch (Exception var4) {
         var4.printStackTrace();
         return ResponseEntity.badRequest().body("Error: " + var4.getMessage());
      }
   }

   @PostMapping({"/forgot-password"})
   public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordDTO dto) {
      try {
         String token = this.userService.forgotPassword(dto.getEmail());
         return ResponseEntity.ok(Collections.singletonMap("token", token));
      } catch (RuntimeException var3) {
         return ResponseEntity.badRequest().body(var3.getMessage());
      }
   }

   @PostMapping({"/reset-password"})
   public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordDTO dto) {
      try {
         this.userService.resetPassword(dto.getToken(), dto.getNewPassword());
         return ResponseEntity.ok(Collections.singletonMap("message", "Password reset successfully"));
      } catch (RuntimeException var3) {
         return ResponseEntity.badRequest().body(var3.getMessage());
      }
   }

   @PostMapping({"/refresh"})
   public ResponseEntity<LoginResponseDTO> refreshToken(@RequestBody RefreshTokenDTO refreshTokenDTO) {
      return ResponseEntity.ok(this.userService.refreshAccessToken(refreshTokenDTO));
   }
}
