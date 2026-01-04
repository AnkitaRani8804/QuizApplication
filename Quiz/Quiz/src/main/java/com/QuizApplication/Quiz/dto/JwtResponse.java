package com.QuizApplication.Quiz.dto;

public class JwtResponse {
    private String accessToken;
    private String refreshToken;
    private long expiresIn; // in seconds

    public JwtResponse(String accessToken, String refreshToken, long expiresIn) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresIn = expiresIn;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}
