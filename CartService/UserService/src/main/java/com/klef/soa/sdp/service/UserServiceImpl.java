package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Role;
import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.repository.UserRepository;
import com.klef.soa.sdp.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Override
	public User addUser(User user) {

		user.setPassword(
				passwordEncoder.encode(user.getPassword()));

		if (user.getRole() == null) {
			user.setRole(Role.USER);
		}

		return userRepository.save(user);
	}

	@Override
	public User getUserById(Long id) {

		return userRepository
				.findById(id)
				.orElse(null);
	}

	@Override
	public List<User> getAllUsers() {

		return userRepository.findAll();
	}

	@Override
	public User updateUser(Long id, User user) {

		User existingUser =
				userRepository.findById(id).orElse(null);

		if (existingUser != null) {

			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setContact(user.getContact());

			if (user.getRole() != null) {
				existingUser.setRole(user.getRole());
			}

			return userRepository.save(existingUser);
		}

		return null;
	}

	@Override
	public void deleteUser(Long id) {

		userRepository.deleteById(id);
	}

	@Override
	public String loginUser(
			String email,
			String password) {

		User user =
				userRepository
						.findByEmail(email)
						.orElse(null);

		if (user != null
				&& passwordEncoder.matches(
						password,
						user.getPassword())) {

			return jwtUtil.generateToken(
					user.getEmail(),
					user.getRole().name());
		}

		return null;
	}
}