package com.lionel.library_management_v1.service.roles;

import com.lionel.library_management_v1.dao.RolesRepository;
import com.lionel.library_management_v1.dto.role.RoleCreateUpdateRequest;
import com.lionel.library_management_v1.dto.role.RoleResponse;
import com.lionel.library_management_v1.dto.role.RoleResponseList;
import com.lionel.library_management_v1.dto.role.RoleStatusUpdateRequest;
import com.lionel.library_management_v1.entity.Role;
import com.lionel.library_management_v1.enumns.LogTypes;
import com.lionel.library_management_v1.exception.role.RoleNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RolesService{
    private static final Logger log = LoggerFactory.getLogger(RoleServiceImpl.class);
    private RolesRepository rolesRepository;
    private JsonMapper jsonMapper;


    public RoleServiceImpl(RolesRepository rolesRepository,JsonMapper jsonMapper) {
        this.rolesRepository = rolesRepository;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public List<RoleResponseList> findAll() {
        List<Role> tempRoles = rolesRepository.findAll();
        ArrayList<RoleResponseList> roles = new ArrayList<>();

        for (Role role : tempRoles){
            roles.add(mapRoleResponseList(role));
        }

        return roles;
    }

    @Override
    public RoleResponse findById(Integer id) {
        Optional<Role> tempRole = rolesRepository.findById(id);

        if(tempRole.isEmpty()){
            throw new RoleNotFoundException();
        }
        Role role = tempRole.get();

        RoleResponse roleResponse = mapRoleResponse(role);
        return roleResponse;
    }

    @Override
    public RoleResponse create(RoleCreateUpdateRequest roleCreateUpdateRequest) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("Role creation requested by : {}, role : {}", userName,roleCreateUpdateRequest.getRole());
        Role tempRole = Role.builder()
                .role(roleCreateUpdateRequest.getRole())
                .enabled(true) // ### BUSINESS LOGIC (BY DEFAULT USER IS ENABLED AS TRUE) DUE TO PRIMITIVE IT MAKES FALSE WE NEED TO INITIALIZE IT AS TRUE
                .build();

        Role dbRole = rolesRepository.save(tempRole);
        log.info("Role creation completed by : {}, role : {}",userName,dbRole.getId());
        RoleResponse roleResponse = mapRoleResponse(dbRole);
        return roleResponse;
    }

    @Transactional
    @Override
    public RoleResponse update(int id, RoleCreateUpdateRequest roleCreateUpdateRequest) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("{} Role updation requested by : {},role id : {}, role : {}", LogTypes.APP_START, userName,id,roleCreateUpdateRequest.getRole());
        // VALIDATE ID
        Optional<Role> dbRole = rolesRepository.findById(id);
        if(dbRole.isEmpty()){
            throw new RoleNotFoundException();
        }
        Role updatedRole = jsonMapper.updateValue(dbRole.get(),roleCreateUpdateRequest);
        RoleResponse roleResponse = mapRoleResponse(updatedRole);
        log.info("{} Role updation completed by : {},role id : {}, role : {}",LogTypes.APP_STOP, userName,id,updatedRole.getRole());
        return roleResponse;
    }

    @Transactional
    @Override
    public RoleResponse updateStatus(int id,RoleStatusUpdateRequest roleStatusUpdateRequest) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("Role status update requested by : {},role id : {}, enabled : {}", userName,id,roleStatusUpdateRequest.getEnabled());
        // VALIDATE ID
        Optional<Role> dbRole = rolesRepository.findById(id);
        if(dbRole.isEmpty()){
            throw new RoleNotFoundException();
        }
        Role updatedRole = jsonMapper.updateValue(dbRole.get(),roleStatusUpdateRequest);

        log.info("Role status update completed by : {},role id : {}, enabled : {}", userName,id,updatedRole.getEnabled());
        RoleResponse roleResponse = mapRoleResponse(updatedRole);

        return roleResponse;
    }


    // ### UTILITY FUNCTIONS
    private RoleResponseList mapRoleResponseList(Role  role){
        RoleResponseList roleResponseList = RoleResponseList.builder()
                .id(role.getId())
                .role(role.getRole())
                .enabled(role.getEnabled())
                .build();
        return  roleResponseList;
    }
    private RoleResponse mapRoleResponse(Role role){
        RoleResponse roleResponse = RoleResponse.builder()
                .id(role.getId())
                .role(role.getRole())
                .enabled(role.getEnabled())
                .createdAt(role.getCreatedAt())
                .createdBy(role.getCreatedBy())
                .updatedAt(role.getUpdatedAt())
                .updatedBy(role.getUpdatedBy())
                .build();
        return roleResponse;
    }

}
