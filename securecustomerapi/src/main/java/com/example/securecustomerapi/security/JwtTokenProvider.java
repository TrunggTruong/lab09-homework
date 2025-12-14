// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {
   @Value("${jwt.secret}")
   private String jwtSecret;
   @Value("${jwt.expiration}")
   private long jwtExpiration;

   public JwtTokenProvider() {
   }

   public String generateToken(Authentication authentication) {
      UserDetails userDetails = (UserDetails)authentication.getPrincipal();
      Date now = new Date();
      Date expiryDate = new Date(now.getTime() + this.jwtExpiration);
      SecretKey key = Keys.hmacShaKeyFor(this.jwtSecret.getBytes(StandardCharsets.UTF_8));
      return Jwts.builder().subject(userDetails.getUsername()).issuedAt(now).expiration(expiryDate).signWith(key).compact();
   }

   public String getUsernameFromToken(String token) {
      SecretKey key = Keys.hmacShaKeyFor(this.jwtSecret.getBytes(StandardCharsets.UTF_8));
      Claims claims = (Claims)Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
      return claims.getSubject();
   }

   public boolean validateToken(String token) {
      try {
         SecretKey key = Keys.hmacShaKeyFor(this.jwtSecret.getBytes(StandardCharsets.UTF_8));
         Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
         return true;
      } catch (MalformedJwtException var3) {
         System.out.println("Invalid JWT token");
      } catch (ExpiredJwtException var4) {
         System.out.println("Expired JWT token");
      } catch (UnsupportedJwtException var5) {
         System.out.println("Unsupported JWT token");
      } catch (IllegalArgumentException var6) {
         System.out.println("JWT claims string is empty");
      }

      return false;
   }
}
