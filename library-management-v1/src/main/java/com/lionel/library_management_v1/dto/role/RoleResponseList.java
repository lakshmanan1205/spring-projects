package com.lionel.library_management_v1.dto.role;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString
@Builder
public class RoleResponseList {
    private Integer id;
    private String role;
    private boolean enabled;
}
