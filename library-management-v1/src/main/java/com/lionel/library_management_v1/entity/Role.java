package com.lionel.library_management_v1.entity;

import com.lionel.library_management_v1.utils.BaseAuditEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "roles")

public class Role extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "role")
    @NotBlank(message = "Enter Valid Role")
    @Size(min = 3,max = 40,message = "Role Name Must have characters between 3 to 40")
    private String role;

    @Column(name = "enabled")
    @NotNull(message = "Enter Valid Enabled status")
    private Boolean enabled = true;

}
