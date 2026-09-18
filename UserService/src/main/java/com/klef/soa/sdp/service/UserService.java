package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.User;

public interface UserService {

	User addUser(User user);

	User getUserById(Long id);

	List<User> getAllUsers();

	User updateUser(Long id, User user);

	void deleteUser(Long id);

	String loginUser(String email, String password);
}