// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.service;

import com.example.securecustomerapi.entity.User;
import com.example.securecustomerapi.repository.UserRepository;
import java.util.Collection;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
   @Autowired
   private UserRepository userRepository;

   public CustomUserDetailsService() {
   }

   public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      User user = (User)this.userRepository.findByUsername(username).orElseThrow(() -> {
         return new UsernameNotFoundException("User not found: " + username);
      });
      return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), user.getIsActive(), true, true, true, this.getAuthorities(user));
   }

   private Collection<? extends GrantedAuthority> getAuthorities(User user) {
      return Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name()));
   }
}
