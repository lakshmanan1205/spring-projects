package com.lionel.library_management_v1.dto.auth;

public class MemberCreateRequest {
    private String userName;
    private String email;
    private String password;
    private String confirm_password;

    public MemberCreateRequest(String userName, String email, String password, String confirm_password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.confirm_password = confirm_password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirm_password() {
        return confirm_password;
    }

    public void setConfirm_password(String confirm_password) {
        this.confirm_password = confirm_password;
    }

    @Override
    public String toString() {
        return "MemberCreateRequest{" +
                "userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", confirm_password='" + confirm_password + '\'' +
                '}';
    }
}
