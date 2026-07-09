package com.tradeguard.backend.auth;

import com.tradeguard.backend.user.User;

public record LoginResponse(Long id, String email, String nickname) {

	public static LoginResponse from(User user) {
		return new LoginResponse(user.getId(), user.getEmail(), user.getNickname());
	}
}
