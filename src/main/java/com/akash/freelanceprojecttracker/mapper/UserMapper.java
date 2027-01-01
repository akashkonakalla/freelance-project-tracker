package com.akash.freelanceprojecttracker.mapper;

import org.springframework.stereotype.Component;

import com.akash.freelanceprojecttracker.dto.request.UserRegistrationRequest;
import com.akash.freelanceprojecttracker.dto.response.UserResponse;
import com.akash.freelanceprojecttracker.model.User;

@Component
public class UserMapper {

	// It is used to DTO to User Entity
	public User toEntity(UserRegistrationRequest request) {

		User user = new User();

		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());

		return user;
	}

	// It converts User Entity to Response DTO
	public UserResponse toResponse(User user) {

		UserResponse response = new UserResponse();

		response.setId(user.getId());
		response.setFullName(user.getFullName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());
		response.setActive(user.isActive());
		response.setCreatedAt(user.getCreatedAt());

		return response;
	}
}
