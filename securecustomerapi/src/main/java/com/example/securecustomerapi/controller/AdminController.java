// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.controller;

import com.example.securecustomerapi.dto.UpdateRoleDTO;
import com.example.securecustomerapi.dto.UserResponseDTO;
import com.example.securecustomerapi.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/admin/users"})
@CrossOrigin(
   origins = {"*"}
)
public class AdminController {
   @Autowired
   private UserService userService;

   public AdminController() {
   }

   @GetMapping
   @PreAuthorize("hasAuthority('ROLE_ADMIN')")
   public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
      return ResponseEntity.ok(this.userService.getAllUsers());
   }

   @PutMapping({"/{id}/role"})
   @PreAuthorize("hasAuthority('ROLE_ADMIN')")
   public ResponseEntity<?> updateUserRole(@PathVariable Long id, @RequestBody @Valid UpdateRoleDTO dto) {
      try {
         UserResponseDTO updatedUser = this.userService.updateUserRole(id, dto.getRole());
         return ResponseEntity.ok(updatedUser);
      } catch (Exception var4) {
         return ResponseEntity.badRequest().body("Error: " + var4.getMessage());
      }
   }

   @PatchMapping({"/{id}/status"})
   @PreAuthorize("hasAuthority('ROLE_ADMIN')")
   public ResponseEntity<UserResponseDTO> toggleUserStatus(@PathVariable Long id) {
      UserResponseDTO updatedUser = this.userService.toggleUserStatus(id);
      return ResponseEntity.ok(updatedUser);
   }
}
