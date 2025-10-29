package com.hz.restaurantmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserCreateDTO {
    @NotBlank private String name;
    @Email @NotBlank private String email;
    @NotBlank private String login;
    @NotBlank private String password;
    @NotNull private String userType;
    private AddressDTO address;

    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getLogin() { return login; } public void setLogin(String login) { this.login = login; }
    public String getPassword() { return password; } public void setPassword(String password) { this.password = password; }
    public String getUserType() { return userType; } public void setUserType(String userType) { this.userType = userType; }
    public AddressDTO getAddress() { return address; } public void setAddress(AddressDTO address) { this.address = address; }
}
