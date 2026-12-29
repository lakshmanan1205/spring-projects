package com.lionel.library_management_v1.dto.user;

import com.lionel.library_management_v1.enumns.FacultyVerification;

public class UserListResponse {
    private Integer id;
    private String userName;
    private String email;
    private boolean isRegistrationCompleted;
    private boolean enabled;
    private String institutionName;
    private String employeeId;
    private FacultyVerification facultyVerification;
    private String role;

    public UserListResponse(Integer id, String userName, String email, boolean isRegistrationCompleted, boolean enabled, String institutionName, String employeeId, FacultyVerification facultyVerification, String role) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.isRegistrationCompleted = isRegistrationCompleted;
        this.enabled = enabled;
        this.institutionName = institutionName;
        this.employeeId = employeeId;
        this.facultyVerification = facultyVerification;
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

    public FacultyVerification getFacultyVerification() {
        return facultyVerification;
    }

    public void setFacultyVerification(FacultyVerification facultyVerification) {
        this.facultyVerification = facultyVerification;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "UserListResponse{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", isRegistrationCompleted=" + isRegistrationCompleted +
                ", enabled=" + enabled +
                ", institutionName='" + institutionName + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", facultyVerification=" + facultyVerification +
                ", role='" + role + '\'' +
                '}';
    }
}
