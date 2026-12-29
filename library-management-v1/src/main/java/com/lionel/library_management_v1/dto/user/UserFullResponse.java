package com.lionel.library_management_v1.dto.user;

import com.lionel.library_management_v1.enumns.FacultyVerification;

import java.time.Instant;

public class UserFullResponse extends UserBasicResponse{
    private String institutionName;
    private String employeeId;
    private FacultyVerification facultyVerification;

    public UserFullResponse(Integer id, String userName, String email,
                            boolean isRegistrationCompleted, boolean enabled,
                            String institutionName, String employeeId, FacultyVerification facultyVerification,
                            Instant createdAt, Instant updatedAt, String createdBy, String updatedBy) {
        super(id, userName, email, isRegistrationCompleted, enabled);
        this.institutionName = institutionName;
        this.employeeId = employeeId;
        this.facultyVerification = facultyVerification;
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

    @Override
    public String toString() {
        return "UserFullResponse{" +
                "institutionName='" + institutionName + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", facultyVerification=" + facultyVerification +
                '}';
    }
}
