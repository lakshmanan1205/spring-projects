package com.lionel.library_management_v1.dto.auth;

public class LogInResponse {

    private Integer id;
    private String userName;
    private String email;
    private boolean isRegistrationCompleted;
    private boolean enabled;
    private String role;

    public LogInResponse(Integer id, String userName, String email,
                         boolean isRegistrationCompleted, boolean enabled,
                         String role) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.isRegistrationCompleted = isRegistrationCompleted;
        this.enabled = enabled;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isRegistrationCompleted() {
        return isRegistrationCompleted;
    }

    public void setRegistrationCompleted(boolean registrationCompleted) {
        isRegistrationCompleted = registrationCompleted;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "LogInResponse{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", isRegistrationCompleted=" + isRegistrationCompleted +
                ", enabled=" + enabled +
                ", role='" + role + '\'' +
                '}';
    }
}
