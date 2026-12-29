package com.lionel.library_management_v1.dto.user;

import com.lionel.library_management_v1.enumns.FacultyVerification;

import java.time.Instant;

public class UserDetailResponse {
    private Integer id;
    private String userName;
    private String email;
    private boolean isRegistrationCompleted;
    private boolean enabled;
    private String institutionName;
    private String employeeId;
    private FacultyVerification facultyVerification;
    private String role;
    private Instant created_at;
    private Integer created_by;
    private Instant updated_at;
    private Integer updated_by;

    public UserDetailResponse(Integer id, String userName, String email,
                              boolean isRegistrationCompleted, boolean enabled,
                              String institutionName, String employeeId, FacultyVerification facultyVerification,
                              String role, Instant created_at, Integer created_by, Instant updated_at, Integer updated_by) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.isRegistrationCompleted = isRegistrationCompleted;
        this.enabled = enabled;
        this.institutionName = institutionName;
        this.employeeId = employeeId;
        this.facultyVerification = facultyVerification;
        this.role = role;
        this.created_at = created_at;
        this.created_by = created_by;
        this.updated_at = updated_at;
        this.updated_by = updated_by;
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

    public Instant getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Instant created_at) {
        this.created_at = created_at;
    }

    public Integer getCreated_by() {
        return created_by;
    }

    public void setCreated_by(Integer created_by) {
        this.created_by = created_by;
    }

    public Instant getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Instant updated_at) {
        this.updated_at = updated_at;
    }

    @Override
    public String toString() {
        return "UserDetailresponse{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", isRegistrationCompleted=" + isRegistrationCompleted +
                ", enabled=" + enabled +
                ", institutionName='" + institutionName + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", facultyVerification=" + facultyVerification +
                ", role='" + role + '\'' +
                ", created_at=" + created_at +
                ", created_by=" + created_by +
                ", updated_at=" + updated_at +
                ", updated_by=" + updated_by +
                '}';
    }
}
