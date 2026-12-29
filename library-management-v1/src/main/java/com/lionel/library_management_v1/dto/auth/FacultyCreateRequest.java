package com.lionel.library_management_v1.dto.auth;

public class FacultyCreateRequest {
    private String userName;
    private String email;
    private String password;
    private String confirm_password;
    private String institutionName;
    private String employeeId;

    public FacultyCreateRequest(String userName, String email, String password, String confirm_password,
                                String institutionName, String employeeId) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.confirm_password = confirm_password;
        this.institutionName = institutionName;
        this.employeeId = employeeId;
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

    public String getInstitutionName() {
        return institutionName;
    }

    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "FacultyCreateRequest{" +
                "userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", confirm_password='" + confirm_password + '\'' +
                ", institutionName='" + institutionName + '\'' +
                ", employeeId='" + employeeId + '\'' +
                '}';
    }
}
