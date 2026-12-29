package com.lionel.library_management_v1.dto.role;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@ToString
@Builder
public class RoleResponse {
    private Integer id;
    private String role;
    private boolean enabled;
    private Instant createdAt;
    private Integer createdBy;
    private Instant updatedAt;
    private Integer updatedBy;
}
