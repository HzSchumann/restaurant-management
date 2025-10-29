package com.hz.restaurantmanagement.dto;

public class LoginResponseDTO {
    private String message;
    private Long userId;
    private String userType;
    public LoginResponseDTO() {}
    public LoginResponseDTO(String message, Long userId, String userType) { this.message = message; this.userId = userId; this.userType = userType; }
    public String getMessage() { return message; } public void setMessage(String message) { this.message = message; }
    public Long getUserId() { return userId; } public void setUserId(Long userId) { this.userId = userId; }
    public String getUserType() { return userType; } public void setUserType(String userType) { this.userType = userType; }
}
