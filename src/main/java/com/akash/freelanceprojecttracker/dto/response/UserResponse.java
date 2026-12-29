package com.akash.freelanceprojecttracker.dto.response;

import java.time.LocalDateTime;

import com.akash.freelanceprojecttracker.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

	private Long id;

	private String fullName;

	private String email;

	private String phone;

	private Role role;

	private boolean active;

	private LocalDateTime createdAt;
}