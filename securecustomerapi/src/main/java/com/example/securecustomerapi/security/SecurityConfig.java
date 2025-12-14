// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.security;

import com.example.securecustomerapi.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
   @Autowired
   private CustomUserDetailsService userDetailsService;
   @Autowired
   private JwtAuthenticationEntryPoint authenticationEntryPoint;
   @Autowired
   private JwtAuthenticationFilter jwtAuthenticationFilter;

   public SecurityConfig() {
   }

   @Bean
   public PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder();
   }

   @Bean
   public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
      return authConfig.getAuthenticationManager();
   }

   @Bean
   public DaoAuthenticationProvider authenticationProvider() {
      DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
      authProvider.setUserDetailsService(this.userDetailsService);
      authProvider.setPasswordEncoder(this.passwordEncoder());
      return authProvider;
   }

   @Bean
   public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
      http.csrf((csrf) -> {
         csrf.disable();
      }).exceptionHandling((exception) -> {
         exception.authenticationEntryPoint(this.authenticationEntryPoint);
      }).sessionManagement((session) -> {
         session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
      }).authorizeHttpRequests((auth) -> {
         ((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)((AuthorizeHttpRequestsConfigurer.AuthorizedUrl)auth.requestMatchers(new String[]{"/api/auth/login", "/api/auth/register", "/api/auth/forgot-password", "/api/auth/reset-password", "/api/auth/refresh"})).permitAll().requestMatchers(new String[]{"/api/auth/change-password"})).authenticated().requestMatchers(HttpMethod.GET, new String[]{"/api/users/profile"})).authenticated().requestMatchers(HttpMethod.PUT, new String[]{"/api/users/profile"})).authenticated().requestMatchers(HttpMethod.DELETE, new String[]{"/api/users/account"})).authenticated().requestMatchers(HttpMethod.GET, new String[]{"/api/users/**"})).hasAuthority("ROLE_ADMIN").requestMatchers(HttpMethod.POST, new String[]{"/api/users/**"})).hasAuthority("ROLE_ADMIN").requestMatchers(HttpMethod.PUT, new String[]{"/api/users/**"})).hasAuthority("ROLE_ADMIN").requestMatchers(HttpMethod.DELETE, new String[]{"/api/users/**"})).hasAuthority("ROLE_ADMIN").requestMatchers(new String[]{"/api/admin/**"})).hasAuthority("ROLE_ADMIN").anyRequest()).authenticated();
      });
      http.authenticationProvider(this.authenticationProvider());
      http.addFilterBefore(this.jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
      return (SecurityFilterChain)http.build();
   }
}
