package com.lionel.library_management_v1.dto.user;

import java.math.BigDecimal;

public class UserBasicProfileResponse extends UserBasicResponse{
    private BigDecimal walletAmount;

    public UserBasicProfileResponse(Integer id, String userName, String email,
                                    boolean isRegistrationCompleted, boolean enabled,
                                    BigDecimal walletAmount) {
        super(id, userName, email, isRegistrationCompleted, enabled);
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
        return "UserBasicProfileResponse{" +
                "walletAmount=" + walletAmount +
                '}';
    }
}
