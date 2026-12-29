package com.lionel.library_management_v1.dto.role;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Builder
public class RoleStatusUpdateRequest {
    @NotNull(message = "Enter Valid Enabled status")
    private Boolean enabled;
}
