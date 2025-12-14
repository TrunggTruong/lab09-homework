// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.service;

import com.example.securecustomerapi.dto.CustomerRequestDTO;
import com.example.securecustomerapi.dto.CustomerResponseDTO;
import java.util.List;

public interface CustomerService {
   List<CustomerResponseDTO> getAllCustomers();

   CustomerResponseDTO getCustomerById(Long id);

   CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO);

   CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO);

   void deleteCustomer(Long id);

   List<CustomerResponseDTO> searchCustomers(String keyword);
}
