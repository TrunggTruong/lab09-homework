// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordDTO {
   private @NotBlank(
   message = "Current password is required"
) String currentPassword;
   private @NotBlank(
   message = "New password is required"
) @Size(
   min = 6,
   message = "New password must be at least 6 characters"
) String newPassword;
   private @NotBlank(
   message = "Confirm password is required"
) String confirmPassword;

   public ChangePasswordDTO() {
   }

   public String getCurrentPassword() {
      return this.currentPassword;
   }

   public void setCurrentPassword(String currentPassword) {
      this.currentPassword = currentPassword;
   }

   public String getNewPassword() {
      return this.newPassword;
   }

   public void setNewPassword(String newPassword) {
      this.newPassword = newPassword;
   }

   public String getConfirmPassword() {
      return this.confirmPassword;
   }

   public void setConfirmPassword(String confirmPassword) {
      this.confirmPassword = confirmPassword;
   }
}
