// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(
   name = "refresh_tokens"
)
public class RefreshToken {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Long id;
   @OneToOne
   @JoinColumn(
      name = "user_id",
      referencedColumnName = "id"
   )
   private User user;
   @Column(
      nullable = false,
      unique = true
   )
   private String token;
   @Column(
      nullable = false
   )
   private LocalDateTime expiryDate;

   public RefreshToken() {
   }

   public Long getId() {
      return this.id;
   }

   public void setId(Long id) {
      this.id = id;
   }

   public User getUser() {
      return this.user;
   }

   public void setUser(User user) {
      this.user = user;
   }

   public String getToken() {
      return this.token;
   }

   public void setToken(String token) {
      this.token = token;
   }

   public LocalDateTime getExpiryDate() {
      return this.expiryDate;
   }

   public void setExpiryDate(LocalDateTime expiryDate) {
      this.expiryDate = expiryDate;
   }
}
