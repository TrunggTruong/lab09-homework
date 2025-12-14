// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {
   private @NotBlank(
   message = "Username is required"
) @Size(
   min = 3,
   max = 50,
   message = "Username must be 3-50 characters"
) String username;
   private @NotBlank(
   message = "Email is required"
) @Email(
   message = "Invalid email format"
) String email;
   private @NotBlank(
   message = "Password is required"
) @Size(
   min = 6,
   message = "Password must be at least 6 characters"
) String password;
   private @NotBlank(
   message = "Full name is required"
) @Size(
   min = 2,
   max = 100,
   message = "Full name must be 2-100 characters"
) String fullName;

   public RegisterRequestDTO() {
   }

   public RegisterRequestDTO(String username, String email, String password, String fullName) {
      this.username = username;
      this.email = email;
      this.password = password;
      this.fullName = fullName;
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
}
