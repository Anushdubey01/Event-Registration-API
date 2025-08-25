package com.example.demo.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Transactional
	public User register(String username, String rawPassword, Role role) {
		User user = new User();
		user.setUsername(username);
		user.setPassword(rawPassword);
		user.setRole(role == null ? Role.USER : role);
		return userRepository.save(user);
	}
} 