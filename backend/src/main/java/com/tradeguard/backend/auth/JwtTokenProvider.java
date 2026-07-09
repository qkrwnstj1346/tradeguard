package com.tradeguard.backend.auth;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.tradeguard.backend.user.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {

	private final SecretKey secretKey;
	private final long accessTokenExpirationMinutes;

	public JwtTokenProvider(
			@Value("${tradeguard.jwt.secret}") String secret,
			@Value("${tradeguard.jwt.access-token-expiration-minutes}") long accessTokenExpirationMinutes) {
		this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.accessTokenExpirationMinutes = accessTokenExpirationMinutes;
	}

	public String createAccessToken(User user) {
		Instant now = Instant.now();
		Instant expiration = now.plus(accessTokenExpirationMinutes, ChronoUnit.MINUTES);

		return Jwts.builder()
				.subject(String.valueOf(user.getId()))
				.claim("email", user.getEmail())
				.claim("role", user.getRole().name())
				.issuedAt(Date.from(now))
				.expiration(Date.from(expiration))
				.signWith(secretKey)
				.compact();
	}
}
