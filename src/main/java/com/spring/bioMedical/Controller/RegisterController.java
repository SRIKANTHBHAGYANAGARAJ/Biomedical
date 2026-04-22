package com.spring.bioMedical.Controller;

import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nulabinc.zxcvbn.Strength;
import com.nulabinc.zxcvbn.Zxcvbn;
import com.spring.bioMedical.entity.Admin; // Change from User to Admin
import com.spring.bioMedical.service.EmailService;
import com.spring.bioMedical.service.UserService;

@Controller
public class RegisterController {

	@Autowired
	private PasswordEncoder passwordEncoder; // Add this

	private UserService userService;
	private EmailService emailService;

	@Autowired
	public RegisterController(UserService userService, EmailService emailService) {
		this.userService = userService;
		this.emailService = emailService;
	}

	// Return registration form template
	@RequestMapping(value="/register", method = RequestMethod.GET)
	public ModelAndView showRegistrationPage(ModelAndView modelAndView, Admin admin){ // Change User to Admin
		modelAndView.addObject("user", admin);
		modelAndView.setViewName("register");
		return modelAndView;
	}

	// Process form input data
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public ModelAndView processRegistrationForm(ModelAndView modelAndView, @Valid Admin admin, BindingResult bindingResult, HttpServletRequest request) { // Change User to Admin

		// Lookup user in database by e-mail
		Admin adminExists = userService.findByEmail(admin.getEmail()); // Change User to Admin

		System.out.println(adminExists);

		if (adminExists != null) {
			modelAndView.addObject("alreadyRegisteredMessage", "Oops!  There is already a user registered with the email provided.");
			modelAndView.setViewName("register");
			bindingResult.reject("email");
		}

		if (bindingResult.hasErrors()) {
			modelAndView.setViewName("register");
		} else { // new user so we create user and send confirmation e-mail
			// Disable user until they click on confirmation link in email
			admin.setEnabled(false);
			admin.setRole("ROLE_USER");

			// Generate random 36-character string token for confirmation link
			admin.setConfirmationToken(UUID.randomUUID().toString());

			userService.saveUser(admin);

			String appUrl = "localhost:8080";

			SimpleMailMessage registrationEmail = new SimpleMailMessage();
			registrationEmail.setTo(admin.getEmail());
			registrationEmail.setSubject("Registration Confirmation");
			registrationEmail.setText("To confirm your e-mail address, please click the link below:\n"
					+ appUrl + "/confirm?token=" + admin.getConfirmationToken());
			registrationEmail.setFrom("spring.email.auth@gmail.com");

			emailService.sendEmail(registrationEmail);

			modelAndView.addObject("confirmationMessage", "A confirmation e-mail has been sent to " + admin.getEmail());
			modelAndView.setViewName("register");
		}

		return modelAndView;
	}

	// Process confirmation link
	@RequestMapping(value="/confirm", method = RequestMethod.GET)
	public ModelAndView confirmRegistration(ModelAndView modelAndView, @RequestParam("token") String token) {

		Admin admin = userService.findByConfirmationToken(token); // Change User to Admin

		if (admin == null) { // No token found in DB
			modelAndView.addObject("invalidToken", "Oops!  This is an invalid confirmation link.");
		} else { // Token found
			modelAndView.addObject("confirmationToken", admin.getConfirmationToken());
		}

		modelAndView.setViewName("confirm");
		return modelAndView;
	}

	// Process confirmation link
	@RequestMapping(value="/confirm", method = RequestMethod.POST)
	public ModelAndView confirmRegistration(ModelAndView modelAndView, BindingResult bindingResult, @RequestParam Map<String, String> requestParams, RedirectAttributes redir) {

		modelAndView.setViewName("confirm");

		Zxcvbn passwordCheck = new Zxcvbn();
		Strength strength = passwordCheck.measure(requestParams.get("password"));

		if (strength.getScore() < 3) {
			bindingResult.reject("password");
			redir.addFlashAttribute("errorMessage", "Your password is too weak.  Choose a stronger one.");
			modelAndView.setViewName("redirect:confirm?token=" + requestParams.get("token"));
			System.out.println(requestParams.get("token"));
			return modelAndView;
		}

		// Find the user associated with the reset token
		Admin admin = userService.findByConfirmationToken(requestParams.get("token")); // Change User to Admin

		// Set new password WITH ENCODING
		admin.setPassword(passwordEncoder.encode(requestParams.get("password"))); // FIXED: Added encoding

		// Set user to enabled
		admin.setEnabled(true);

		// Save user
		userService.saveUser(admin);

		modelAndView.addObject("successMessage", "Your password has been set!");
		return modelAndView;
	}
}