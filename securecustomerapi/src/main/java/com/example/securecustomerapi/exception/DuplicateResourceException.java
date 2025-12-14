// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateResourceException extends RuntimeException {
   public DuplicateResourceException(String message) {
      super(message);
   }
}
