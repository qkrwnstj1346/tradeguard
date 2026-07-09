package com.tradeguard.backend.common.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

	DUPLICATE_EMAIL("USER_409", "Email already exists.", HttpStatus.CONFLICT),
	INVALID_LOGIN_CREDENTIALS("AUTH_401", "Invalid email or password.", HttpStatus.UNAUTHORIZED),
	INVALID_INPUT_VALUE("COMMON_400", "Invalid input value.", HttpStatus.BAD_REQUEST),
	INTERNAL_SERVER_ERROR("COMMON_500", "Internal server error.", HttpStatus.INTERNAL_SERVER_ERROR);

	private final String code;
	private final String message;
	private final HttpStatus httpStatus;

	ErrorCode(String code, String message, HttpStatus httpStatus) {
		this.code = code;
		this.message = message;
		this.httpStatus = httpStatus;
	}

	public String getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}
}
