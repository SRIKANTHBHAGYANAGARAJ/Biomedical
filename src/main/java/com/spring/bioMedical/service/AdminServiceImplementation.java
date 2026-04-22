package com.spring.bioMedical.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.bioMedical.entity.Admin;
import com.spring.bioMedical.repository.AdminRepository;

@Service
public class AdminServiceImplementation implements AdminService {

	private AdminRepository adminRepository;

	@Autowired
	public AdminServiceImplementation(AdminRepository adminRepository) {
		this.adminRepository = adminRepository;
	}

	@Override
	public List<Admin> findAll() {
		return adminRepository.findAll();
	}

	@Override
	public void save(Admin admin) {
		adminRepository.save(admin);
	}

	@Override
	public Admin findByEmail(String email) {
		return adminRepository.findByEmail(email);
	}

	@Override
	public List<Admin> findByRole(String role) {
		return adminRepository.findByRole(role);
	}
}