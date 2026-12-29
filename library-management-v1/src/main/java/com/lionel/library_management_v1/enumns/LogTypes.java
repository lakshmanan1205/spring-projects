package com.lionel.library_management_v1.enumns;

public enum LogTypes {
    APP_START("[APP-START]"),APP_STOP("[APP-STOP]"),APP_WARN("[APP-WARN]"),APP_ERROR("[APP-ERROR]");
    private String type;
    LogTypes(String type){
        this.type = type;
    }
    public String getLogType(){
        return type;
    }
}
