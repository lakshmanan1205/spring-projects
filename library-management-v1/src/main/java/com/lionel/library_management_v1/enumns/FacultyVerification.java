package com.lionel.library_management_v1.enumns;

public enum FacultyVerification {
    PENDING(0),APPROVED(1),REJECTED(2);

    private final int code;

    FacultyVerification(int code){
        this.code = code;
    }
    public int getCode(){
        return code;
    }
}
