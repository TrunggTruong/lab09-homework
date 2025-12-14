// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public class UserResponseDTO {
   private Long id;
   private String username;
   private String email;
   private String fullName;
   private String role;
   private Boolean isActive;
   @JsonFormat(
      pattern = "yyyy-MM-dd HH:mm:ss"
   )
   private LocalDateTime createdAt;

   public UserResponseDTO() {
   }

   public UserResponseDTO(Long id, String username, String email, String fullName, String role, Boolean isActive, LocalDateTime createdAt) {
      this.id = id;
      this.username = username;
      this.email = email;
      this.fullName = fullName;
      this.role = role;
      this.isActive = isActive;
      this.createdAt = createdAt;
   }

   public Long getId() {
      return this.id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String fullName) {
      this.fullName = fullName;
   }

   public String getRole() {
      return this.role;
   }

   public void setRole(String role) {
      this.role = role;
   }

   public Boolean getIsActive() {
      return this.isActive;
   }

   public void setIsActive(Boolean isActive) {
      this.isActive = isActive;
   }

   public LocalDateTime getCreatedAt() {
      return this.createdAt;
   }

   public void setCreatedAt(LocalDateTime createdAt) {
      this.createdAt = createdAt;
   }

   public UserResponseDTO(Long id, String username, String email, String fullName, String role) {
      this.id = id;
      this.username = username;
      this.email = email;
      this.fullName = fullName;
      this.role = role;
   }
}
