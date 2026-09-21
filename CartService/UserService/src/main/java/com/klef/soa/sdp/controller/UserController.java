package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.service.UserService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/user")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/add")
	public ResponseEntity<User> addUser(@RequestBody User user) {

		User savedUser = userService.addUser(user);

		return new ResponseEntity<>(
				savedUser,
				HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<String> loginUser(
			@RequestBody User user) {

		String token = userService.loginUser(
				user.getEmail(),
				user.getPassword());

		if (token != null) {

			return new ResponseEntity<>(
					token,
					HttpStatus.OK);
		}

		return new ResponseEntity<>(
				"Invalid Email or Password",
				HttpStatus.UNAUTHORIZED);
	}

	@GetMapping("/displayall")
	public ResponseEntity<List<User>> getAllUsers() {

		return new ResponseEntity<>(
				userService.getAllUsers(),
				HttpStatus.OK);
	}

	@GetMapping("/display/{id}")
	public ResponseEntity<User> getUserById(
			@PathVariable Long id) {

		User user = userService.getUserById(id);

		if (user != null) {

			return new ResponseEntity<>(
					user,
					HttpStatus.OK);
		}

		return new ResponseEntity<>(
				HttpStatus.NOT_FOUND);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<User> updateUser(
			@PathVariable Long id,
			@RequestBody User user) {

		User updatedUser =
				userService.updateUser(id, user);

		if (updatedUser != null) {

			return new ResponseEntity<>(
					updatedUser,
					HttpStatus.OK);
		}

		return new ResponseEntity<>(
				HttpStatus.NOT_FOUND);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteUser(
			@PathVariable Long id) {

		User existingUser =
				userService.getUserById(id);

		if (existingUser != null) {

			userService.deleteUser(id);

			return new ResponseEntity<>(
					"User Deleted Successfully",
					HttpStatus.OK);
		}

		return new ResponseEntity<>(
				"User Not Found",
				HttpStatus.NOT_FOUND);
	}
}