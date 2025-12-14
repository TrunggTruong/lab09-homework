// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.service;

import com.example.securecustomerapi.dto.CustomerRequestDTO;
import com.example.securecustomerapi.dto.CustomerResponseDTO;
import com.example.securecustomerapi.entity.Customer;
import com.example.securecustomerapi.exception.DuplicateResourceException;
import com.example.securecustomerapi.exception.ResourceNotFoundException;
import com.example.securecustomerapi.repository.CustomerRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {
   @Autowired
   private CustomerRepository customerRepository;

   public CustomerServiceImpl() {
   }

   public List<CustomerResponseDTO> getAllCustomers() {
      return (List)this.customerRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
   }

   public CustomerResponseDTO getCustomerById(Long id) {
      Customer customer = (Customer)this.customerRepository.findById(id).orElseThrow(() -> {
         return new ResourceNotFoundException("Customer not found with id: " + String.valueOf(id));
      });
      return this.convertToDTO(customer);
   }

   public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {
      if (this.customerRepository.existsByEmail(request.getEmail())) {
         throw new DuplicateResourceException("Email already exists: " + request.getEmail());
      } else {
         Customer customer = new Customer();
         customer.setFullName(request.getFullName());
         customer.setEmail(request.getEmail());
         customer.setPhone(request.getPhone());
         customer.setAddress(request.getAddress());
         return this.convertToDTO((Customer)this.customerRepository.save(customer));
      }
   }

   public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO request) {
      Customer customer = (Customer)this.customerRepository.findById(id).orElseThrow(() -> {
         return new ResourceNotFoundException("Customer not found with id: " + String.valueOf(id));
      });
      if (!customer.getEmail().equals(request.getEmail()) && this.customerRepository.existsByEmail(request.getEmail())) {
         throw new DuplicateResourceException("Email already exists");
      } else {
         customer.setFullName(request.getFullName());
         customer.setEmail(request.getEmail());
         customer.setPhone(request.getPhone());
         customer.setAddress(request.getAddress());
         return this.convertToDTO((Customer)this.customerRepository.save(customer));
      }
   }

   public void deleteCustomer(Long id) {
      if (!this.customerRepository.existsById(id)) {
         throw new ResourceNotFoundException("Customer not found with id: " + String.valueOf(id));
      } else {
         this.customerRepository.deleteById(id);
      }
   }

   public List<CustomerResponseDTO> searchCustomers(String keyword) {
      return keyword != null && !keyword.trim().isEmpty() ? (List)this.customerRepository.search(keyword).stream().map(this::convertToDTO).collect(Collectors.toList()) : this.getAllCustomers();
   }

   private CustomerResponseDTO convertToDTO(Customer customer) {
      return new CustomerResponseDTO(customer.getId(), customer.getFullName(), customer.getEmail(), customer.getPhone(), customer.getAddress());
   }
}
