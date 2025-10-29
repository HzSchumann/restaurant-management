package com.hz.restaurantmanagement.dto;

import java.time.Instant;

public class UserResponseDTO {
    private Long id; private String name; private String email; private String login; private String userType;
    private AddressDTO address; private Instant lastModified;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getLogin() { return login; } public void setLogin(String login) { this.login = login; }
    public String getUserType() { return userType; } public void setUserType(String userType) { this.userType = userType; }
    public AddressDTO getAddress() { return address; } public void setAddress(AddressDTO address) { this.address = address; }
    public Instant getLastModified() { return lastModified; } public void setLastModified(Instant lastModified) { this.lastModified = lastModified; }
}
