package com.dt.user_profile_submission.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.dt.user_profile_submission.model.User;
import com.dt.user_profile_submission.repository.UserRepository;
import com.dt.user_profile_submission.service.MasterDataService;

import jakarta.validation.Valid;

@Controller
public class UserController {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private MasterDataService masterDataService;

	@GetMapping("/")
	public String showForm(Model model) {
		model.addAttribute("user", new User());
		model.addAttribute("countries", masterDataService.getCountries());
		model.addAttribute("languages", masterDataService.getLanguages());
		model.addAttribute("skills", masterDataService.getSkills());
		return "form";
	}

	@PostMapping("/submit")
	public String handleForm(@Valid @ModelAttribute("user") User user, BindingResult result, Model model) {

		model.addAttribute("countries", masterDataService.getCountries());
		model.addAttribute("languages", masterDataService.getLanguages());
		model.addAttribute("skills", masterDataService.getSkills());

		if (result.hasErrors()) {
			return "form";
		}

		userRepository.save(user);
		return "redirect:/sucess";

	}

	@GetMapping("/sucess")
	public String showSucess() {
		return "success";
	}

	@GetMapping("/users")
	public String listUsers(Model model) {

		model.addAttribute("users", userRepository.findAll());
		return "users";
	}

	@GetMapping("/edit/{id}")
	public String editUser(@PathVariable Long id, Model model) {
		User user = userRepository.findById(id).orElseThrow();

		model.addAttribute("user", user);
		model.addAttribute("countries", masterDataService.getCountries());
		model.addAttribute("languages", masterDataService.getLanguages());
		model.addAttribute("skills", masterDataService.getSkills());

		return "update";
	}

	@PostMapping("/update")
	public String updateUser(@Valid @ModelAttribute("user") User user, BindingResult result, Model model) {

		model.addAttribute("countries", masterDataService.getCountries());
		model.addAttribute("languages", masterDataService.getLanguages());
		model.addAttribute("skills", masterDataService.getSkills());

		if (result.hasErrors()) {
			return "update";
		}

		userRepository.save(user);
		return "redirect:/users";
	}

	@GetMapping("/delete/{id}")
	public String deleteUser(@PathVariable Long id) {
		userRepository.deleteById(id);
		return "redirect:/users";
	}

}
