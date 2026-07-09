package com.tradeguard.backend.auth;

import com.tradeguard.backend.user.User;

public record LoginResponse(Long id, String email, String nickname, String tokenType, String accessToken) {

	public static LoginResponse from(User user, String accessToken) {
		return new LoginResponse(user.getId(), user.getEmail(), user.getNickname(), "Bearer", accessToken);
	}
}
