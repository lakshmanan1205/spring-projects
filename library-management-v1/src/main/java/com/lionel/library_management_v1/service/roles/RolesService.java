package com.lionel.library_management_v1.service.roles;

import com.lionel.library_management_v1.dto.role.RoleCreateUpdateRequest;
import com.lionel.library_management_v1.dto.role.RoleResponse;
import com.lionel.library_management_v1.dto.role.RoleResponseList;
import com.lionel.library_management_v1.dto.role.RoleStatusUpdateRequest;

import java.util.List;

public interface RolesService {
    public List<RoleResponseList> findAll();
    public RoleResponse findById(Integer id);
    public RoleResponse create(RoleCreateUpdateRequest roleCreateUpdateRequest);
    public RoleResponse update(int id,RoleCreateUpdateRequest roleCreateUpdateRequest);
    public RoleResponse updateStatus(int id,RoleStatusUpdateRequest roleStatusUpdateRequest);
//    public void deleteById(Integer id);
}
