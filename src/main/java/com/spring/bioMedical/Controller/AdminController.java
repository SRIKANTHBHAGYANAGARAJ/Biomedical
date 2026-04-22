package com.spring.bioMedical.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.bioMedical.entity.Admin;
import com.spring.bioMedical.entity.Appointment;
import com.spring.bioMedical.service.AdminServiceImplementation;
import com.spring.bioMedical.service.AppointmentServiceImplementation;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private AdminServiceImplementation adminServiceImplementation;
	private AppointmentServiceImplementation appointmentServiceImplementation;

	@Autowired
	public AdminController(AdminServiceImplementation adminServiceImplementation,
						   AppointmentServiceImplementation appointmentServiceImplementation) {
		this.adminServiceImplementation = adminServiceImplementation;
		this.appointmentServiceImplementation = appointmentServiceImplementation;
	}

	@RequestMapping("/index")
	public String index(Model model) {
		updateLastSeen();
		return "admin/index";
	}

	@RequestMapping("/user-details")
	public String userDetails(Model model) {
		updateLastSeen();
		List<Admin> list = adminServiceImplementation.findByRole("ROLE_USER");
		model.addAttribute("users", list);
		return "admin/user-details";
	}

	@RequestMapping("/doctor-details")
	public String doctorDetails(Model model) {
		updateLastSeen();
		List<Admin> list = adminServiceImplementation.findByRole("ROLE_DOCTOR");
		model.addAttribute("doctors", list);
		return "admin/doctor-details";
	}

	@RequestMapping("/appointments")
	public String appointments(Model model) {
		updateLastSeen();
		List<Appointment> list = appointmentServiceImplementation.findAll();
		model.addAttribute("appointments", list);
		return "admin/appointments";
	}

	@GetMapping("/add-doctor")
	public String showFormForAdd(Model model) {
		updateLastSeen();
		Admin admin = new Admin();
		model.addAttribute("doctor", admin);
		return "admin/add-doctor";
	}

	@PostMapping("/save-doctor")
	public String saveDoctor(@ModelAttribute("doctor") Admin admin) {
		admin.setRole("ROLE_DOCTOR");
		admin.setEnabled(true);
		adminServiceImplementation.save(admin);
		return "redirect:/admin/doctor-details";
	}

	private void updateLastSeen() {
		String username;
		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		if (principal instanceof UserDetails) {
			username = ((UserDetails) principal).getUsername();
		} else {
			username = principal.toString();
		}

		Admin admin = adminServiceImplementation.findByEmail(username);
		if (admin != null) {
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date now = new Date();
			String log = formatter.format(now);
			admin.setLastseen(log);
			adminServiceImplementation.save(admin);
		}
	}
}