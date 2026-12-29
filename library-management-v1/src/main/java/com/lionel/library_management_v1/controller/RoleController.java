package com.lionel.library_management_v1.controller;

import com.lionel.library_management_v1.dto.role.RoleCreateUpdateRequest;
import com.lionel.library_management_v1.dto.role.RoleResponse;
import com.lionel.library_management_v1.dto.role.RoleResponseList;
import com.lionel.library_management_v1.dto.role.RoleStatusUpdateRequest;
import com.lionel.library_management_v1.service.roles.RolesService;
import com.lionel.library_management_v1.utils.Utils;
import com.lionel.library_management_v1.utils.ValidResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {
    private RolesService rolesService;

    public RoleController(RolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping()
    public ResponseEntity<ValidResponse<List<RoleResponseList>>> getAllRoles(){
        return Utils.createResponse(rolesService.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ValidResponse<RoleResponse>> getRoleByID(@PathVariable Integer id){
        return Utils.createResponse(rolesService.findById(id),HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<ValidResponse<RoleResponse>> createRole(@Valid @RequestBody RoleCreateUpdateRequest roleCreateUpdateRequest){
        return Utils.createResponse(rolesService.create(roleCreateUpdateRequest),HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ValidResponse<RoleResponse>> updateRole(@PathVariable int id,
                                                    @Valid @RequestBody RoleCreateUpdateRequest roleCreateUpdateRequest){
        return Utils.createResponse(rolesService.update(id,roleCreateUpdateRequest),HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ValidResponse<RoleResponse>> updateRoleStatus(@PathVariable int id,
                                                                        @Valid  @RequestBody RoleStatusUpdateRequest patchPayload){
        return Utils.createResponse(rolesService.updateStatus(id,patchPayload),HttpStatus.OK);
    }

}
