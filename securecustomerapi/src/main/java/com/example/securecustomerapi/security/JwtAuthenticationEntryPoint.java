// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
   public JwtAuthenticationEntryPoint() {
   }

   public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {
      response.setContentType("application/json;charset=UTF-8");
      response.setStatus(401);
      Map<String, Object> data = new HashMap();
      data.put("timestamp", LocalDateTime.now().toString());
      data.put("status", 401);
      data.put("error", "Unauthorized");
      data.put("message", "Authentication required. Please provide valid JWT token.");
      data.put("path", request.getRequestURI());
      ObjectMapper objectMapper = new ObjectMapper();
      response.getWriter().write(objectMapper.writeValueAsString(data));
   }
}
