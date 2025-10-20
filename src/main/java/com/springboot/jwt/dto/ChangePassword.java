package com.springboot.jwt.dto;

import lombok.Data;

@Data
public class ChangePassword {

	private String currentPassword;
	private String newPassword;
}
