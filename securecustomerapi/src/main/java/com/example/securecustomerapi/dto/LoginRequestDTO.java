// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDTO {
   private @NotBlank(
   message = "Username is required"
) String username;
   private @NotBlank(
   message = "Password is required"
) String password;

   public LoginRequestDTO() {
   }

   public LoginRequestDTO(String username, String password) {
      this.username = username;
      this.password = password;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String password) {
      this.password = password;
   }
}
