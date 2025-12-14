// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.example.securecustomerapi.repository;

import com.example.securecustomerapi.entity.Customer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
   boolean existsByEmail(String email);

   @Query("SELECT c FROM Customer c WHERE c.fullName LIKE %?1% OR c.email LIKE %?1%")
   List<Customer> search(String keyword);
}
