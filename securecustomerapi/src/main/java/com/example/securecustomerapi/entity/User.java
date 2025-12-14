// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(
   name = "users"
)
public class User {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @Column(
      unique = true,
      nullable = false,
      length = 50
   )
   private String username;
   @Column(
      unique = true,
      nullable = false,
      length = 100
   )
   private String email;
   @Column(
      nullable = false
   )
   private String password;
   @Column(
      name = "full_name",
      nullable = false,
      length = 100
   )
   private String fullName;
   @Enumerated(EnumType.STRING)
   @Column(
      name = "role"
   )
   private Role role;
   @Column(
      name = "is_active",
      nullable = false
   )
   private Boolean isActive = true;
   @Column(
      name = "created_at",
      updatable = false
   )
   private LocalDateTime createdAt;
   @Column(
      name = "updated_at"
   )
   private LocalDateTime updatedAt;
   private String resetToken;
   private LocalDateTime resetTokenExpiry;

   @PrePersist
   protected void onCreate() {
      this.createdAt = LocalDateTime.now();
      this.updatedAt = LocalDateTime.now();
   }

   @PreUpdate
   protected void onUpdate() {
      this.updatedAt = LocalDateTime.now();
   }

   public User() {
   }

   public User(String username, String email, String password, String fullName, Role role) {
      this.username = username;
      this.email = email;
      this.password = password;
      this.fullName = fullName;
      this.role = role;
   }

   public String getResetToken() {
      return this.resetToken;
   }

   public void setResetToken(String resetToken) {
      this.resetToken = resetToken;
   }

   public LocalDateTime getResetTokenExpiry() {
      return this.resetTokenExpiry;
   }

   public void setResetTokenExpiry(LocalDateTime resetTokenExpiry) {
      this.resetTokenExpiry = resetTokenExpiry;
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

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String fullName) {
      this.fullName = fullName;
   }

   public Role getRole() {
      return this.role;
   }

   public void setRole(Role role) {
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

   public LocalDateTime getUpdatedAt() {
      return this.updatedAt;
   }

   public void setUpdatedAt(LocalDateTime updatedAt) {
      this.updatedAt = updatedAt;
   }
}
