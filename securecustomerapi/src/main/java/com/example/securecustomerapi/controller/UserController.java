// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.controller;

import com.example.securecustomerapi.dto.UpdateProfileDTO;
import com.example.securecustomerapi.dto.UserResponseDTO;
import com.example.securecustomerapi.service.UserService;
import jakarta.validation.Valid;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/users"})
@CrossOrigin(
   origins = {"*"}
)
public class UserController {
   @Autowired
   private UserService userService;

   public UserController() {
   }

   private String getCurrentUsername() {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      return authentication.getName();
   }

   @GetMapping({"/profile"})
   public ResponseEntity<?> getProfile() {
      try {
         String username = this.getCurrentUsername();
         UserResponseDTO userProfile = this.userService.getUserProfile(username);
         return ResponseEntity.ok(userProfile);
      } catch (Exception var3) {
         var3.printStackTrace();
         return ResponseEntity.status(500).body("\ud83d\udd25 ERROR: " + var3.getMessage());
      }
   }

   @PutMapping({"/profile"})
   public ResponseEntity<?> updateProfile(@RequestBody @Valid UpdateProfileDTO dto) {
      try {
         String username = this.getCurrentUsername();
         UserResponseDTO updatedUser = this.userService.updateProfile(username, dto);
         return ResponseEntity.ok(updatedUser);
      } catch (Exception var4) {
         return ResponseEntity.status(500).body("\ud83d\udd25 UPDATE ERROR: " + var4.getMessage());
      }
   }

   @DeleteMapping({"/account"})
   public ResponseEntity<?> deleteAccount(@RequestParam String password) {
      try {
         String username = this.getCurrentUsername();
         this.userService.deleteAccount(username, password);
         return ResponseEntity.ok(Collections.singletonMap("message", "Account deleted successfully"));
      } catch (Exception var3) {
         return ResponseEntity.badRequest().body(Collections.singletonMap("error", var3.getMessage()));
      }
   }
}
