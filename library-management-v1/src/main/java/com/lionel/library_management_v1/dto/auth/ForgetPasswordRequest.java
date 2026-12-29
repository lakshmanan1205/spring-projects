package com.lionel.library_management_v1.dto.auth;

public class ForgetPasswordRequest {
    private Integer id;
    private String password;
    private String confirm_password;

    public ForgetPasswordRequest(Integer id, String password, String confirm_password) {
        this.id = id;
        this.password = password;
        this.confirm_password = confirm_password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
        return "ForgetPasswordRequest{" +
                "id=" + id +
                ", password='" + password + '\'' +
                ", confirm_password='" + confirm_password + '\'' +
                '}';
    }
}
