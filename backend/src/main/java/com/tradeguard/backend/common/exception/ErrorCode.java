package com.tradeguard.backend.common.exception;

public enum ErrorCode {

	DUPLICATE_EMAIL("USER_409", "Email already exists."),
	INVALID_INPUT_VALUE("COMMON_400", "Invalid input value."),
	INTERNAL_SERVER_ERROR("COMMON_500", "Internal server error.");

	private final String code;
	private final String message;

	ErrorCode(String code, String message) {
		this.code = code;
		this.message = message;
	}

	public String getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}
