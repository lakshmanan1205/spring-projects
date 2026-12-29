package com.lionel.library_management_v1.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Builder
public class RoleCreateUpdateRequest {
    @NotBlank(message = "Enter Valid Role")
    @Size(min = 3,max = 40,message = "Role Name Must have characters between 3 to 40")
    private String role;
}
