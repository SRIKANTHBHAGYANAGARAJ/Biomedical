package com.spring.bioMedical.repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.spring.bioMedical.entity.Admin; // Change from User to Admin

@Repository("userRepository")
public interface UserRepository extends CrudRepository<Admin, Long> { // Change User to Admin

	Admin findByEmail(String email); // Change return type

	Admin findByConfirmationToken(String confirmationToken); // Change return type

	List<Admin> findAll(); // Change return type
}