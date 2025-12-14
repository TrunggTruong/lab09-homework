// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.controller;

import com.example.securecustomerapi.dto.CustomerRequestDTO;
import com.example.securecustomerapi.dto.CustomerResponseDTO;
import com.example.securecustomerapi.service.CustomerService;
import com.example.securecustomerapi.service.UserService;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/customers"})
@CrossOrigin(
   origins = {"*"}
)
public class CustomerRestController {
   @Autowired
   private CustomerService customerService;
   @Autowired
   private UserService userService;

   public CustomerRestController() {
   }

   @GetMapping
   public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {
      List<CustomerResponseDTO> customers = this.customerService.getAllCustomers();
      return ResponseEntity.ok(customers);
   }

   @GetMapping({"/{id}"})
   public ResponseEntity<CustomerResponseDTO> getCustomerById(@PathVariable Long id) {
      CustomerResponseDTO customer = this.customerService.getCustomerById(id);
      return ResponseEntity.ok(customer);
   }

   @PostMapping
   @PreAuthorize("hasRole('ADMIN')")
   public ResponseEntity<CustomerResponseDTO> createCustomer(@RequestBody @Valid CustomerRequestDTO requestDTO) {
      CustomerResponseDTO created = this.customerService.createCustomer(requestDTO);
      return ResponseEntity.status(HttpStatus.CREATED).body(created);
   }

   @PutMapping({"/{id}"})
   @PreAuthorize("hasRole('ADMIN')")
   public ResponseEntity<CustomerResponseDTO> updateCustomer(@PathVariable Long id, @RequestBody @Valid CustomerRequestDTO requestDTO) {
      CustomerResponseDTO updated = this.customerService.updateCustomer(id, requestDTO);
      return ResponseEntity.ok(updated);
   }

   @DeleteMapping({"/{id}"})
   @PreAuthorize("hasRole('ADMIN')")
   public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable Long id) {
      this.customerService.deleteCustomer(id);
      Map<String, String> response = new HashMap();
      response.put("message", "Customer deleted successfully");
      return ResponseEntity.ok(response);
   }

   @GetMapping({"/search"})
   public ResponseEntity<List<CustomerResponseDTO>> searchCustomers(@RequestParam String keyword) {
      List<CustomerResponseDTO> customers = this.customerService.searchCustomers(keyword);
      return ResponseEntity.ok(customers);
   }

   private String getCurrentUsername() {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      return authentication.getName();
   }
}
