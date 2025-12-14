// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
   public GlobalExceptionHandler() {
   }

   @ExceptionHandler({ResourceNotFoundException.class})
   public ResponseEntity<Object> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest request) {
      Map<String, Object> body = new HashMap();
      body.put("timestamp", LocalDateTime.now());
      body.put("message", exception.getMessage());
      body.put("status", HttpStatus.NOT_FOUND.value());
      return new ResponseEntity(body, HttpStatus.NOT_FOUND);
   }

   @ExceptionHandler({DuplicateResourceException.class})
   public ResponseEntity<Object> handleDuplicateResourceException(DuplicateResourceException exception, WebRequest request) {
      Map<String, Object> body = new HashMap();
      body.put("timestamp", LocalDateTime.now());
      body.put("message", exception.getMessage());
      body.put("status", HttpStatus.CONFLICT.value());
      return new ResponseEntity(body, HttpStatus.CONFLICT);
   }

   @ExceptionHandler({Exception.class})
   public ResponseEntity<Object> handleGlobalException(Exception exception, WebRequest request) {
      Map<String, Object> body = new HashMap();
      body.put("timestamp", LocalDateTime.now());
      body.put("message", "Internal Server Error");
      body.put("details", exception.getMessage());
      body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
      return new ResponseEntity(body, HttpStatus.INTERNAL_SERVER_ERROR);
   }
}
