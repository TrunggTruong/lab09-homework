// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.dto;

import jakarta.validation.constraints.NotNull;

public class UpdateRoleDTO {
   private @NotNull(
   message = "Role is required"
) String role;

   public UpdateRoleDTO() {
   }

   public String getRole() {
      return this.role;
   }

   public void setRole(String role) {
      this.role = role;
   }
}
