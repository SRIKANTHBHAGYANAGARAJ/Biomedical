package com.spring.bioMedical.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.bioMedical.entity.Admin; // Change from User to Admin
import com.spring.bioMedical.repository.UserRepository;

@Service("userService")
public class UserService {

	private UserRepository userRepository;

	@Autowired
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Admin findByEmail(String email) { // Change return type
		return userRepository.findByEmail(email);
	}

	public Admin findByConfirmationToken(String confirmationToken) { // Change return type
		return userRepository.findByConfirmationToken(confirmationToken);
	}

	public void saveUser(Admin admin) { // Change parameter type
		userRepository.save(admin);
	}

	public List<Admin> findAll() { // Change return type
		return userRepository.findAll();
	}
}