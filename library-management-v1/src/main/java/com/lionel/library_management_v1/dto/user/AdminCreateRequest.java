package com.lionel.library_management_v1.dto.user;

import java.math.BigDecimal;

public class AdminCreateRequest {

    private String userName;
    private String email;
    private BigDecimal initialDeposit;

    public AdminCreateRequest(String userName, String email, BigDecimal initialDeposit) {
        this.userName = userName;
        this.email = email;
        this.initialDeposit = initialDeposit;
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

    public BigDecimal getInitialDeposit() {
        return initialDeposit;
    }

    public void setInitialDeposit(BigDecimal initialDeposit) {
        this.initialDeposit = initialDeposit;
    }

    @Override
    public String toString() {
        return "AdminCreateRequest{" +
                "userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", initialDeposit=" + initialDeposit +
                '}';
    }
}
