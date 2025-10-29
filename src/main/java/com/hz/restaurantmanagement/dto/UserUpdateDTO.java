package com.hz.restaurantmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public class UserUpdateDTO {
    @NotBlank private String name;
    @Email private String email;
    private AddressDTO address;

    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public AddressDTO getAddress() { return address; } public void setAddress(AddressDTO address) { this.address = address; }
}
