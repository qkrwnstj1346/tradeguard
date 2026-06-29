package com.tradeguard.backend.common.response;

public record ErrorResponse(boolean success, String message, String code) {

	public static ErrorResponse of(String code, String message) {
		return new ErrorResponse(false, message, code);
	}
}
