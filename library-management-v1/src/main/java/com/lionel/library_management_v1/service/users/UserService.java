package com.lionel.library_management_v1.service.users;

import com.lionel.library_management_v1.dto.user.UserBasicResponse;
import com.lionel.library_management_v1.dto.user.UserFullResponse;
import com.lionel.library_management_v1.dto.user.AdminCreateRequest;

import java.util.List;

public interface UserService {
    public List<UserFullResponse> findAll();
    public UserFullResponse findByID(int id);
    public UserBasicResponse createAdmin(AdminCreateRequest user);
//    public UserFullResponse save(UserRequest user);
//    public User update(User user);
//    public void deleteByID(int id);
}
