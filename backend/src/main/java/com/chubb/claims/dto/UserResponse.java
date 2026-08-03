package com.chubb.claims.dto;
public class UserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String market;
    
    public UserResponse(Long id, String email, String firstName, String lastName, String role, String market) {
        this.id = id; this.email = email; this.firstName = firstName; this.lastName = lastName;
        this.role = role; this.market = market;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getMarket() { return market; }
    public void setMarket(String market) { this.market = market; }
}