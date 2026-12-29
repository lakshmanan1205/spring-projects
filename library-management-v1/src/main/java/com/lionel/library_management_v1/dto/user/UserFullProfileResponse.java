package com.lionel.library_management_v1.dto.user;

import com.lionel.library_management_v1.enumns.FacultyVerification;

import java.math.BigDecimal;
import java.time.Instant;

public class UserFullProfileResponse extends UserFullResponse{
    private BigDecimal walletAmount;

    public UserFullProfileResponse(Integer id, String userName, String email,
                                   boolean isRegistrationCompleted, boolean enabled,
                                   Instant createdAt, Instant updatedAt, String createdBy, String updatedBy, String institutionName, String employeeId, FacultyVerification facultyVerification,
                                   BigDecimal walletAmount) {
        super(id, userName, email, isRegistrationCompleted, enabled, institutionName, employeeId, facultyVerification, createdAt, updatedAt, createdBy, updatedBy);
        this.walletAmount = walletAmount;
    }

    public BigDecimal getWalletAmount() {
        return walletAmount;
    }

    public void setWalletAmount(BigDecimal walletAmount) {
        this.walletAmount = walletAmount;
    }

    @Override
    public String toString() {
        return "UserFullProfileResponse{" +
                "walletAmount=" + walletAmount +
                '}';
    }
}
