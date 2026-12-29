package com.lionel.library_management_v1.enumns;

public enum DepositType {
    REGISTRATION_FEE(0),RECHARGE(1),INITIAL_DEPOSIT(2),REVERSAL(3);
    private int code;
    DepositType(int code){
        this.code = code;
    }
    public int getCode(){
        return this.code;
    }
}
