package com.lionel.library_management_v1.controller;

import com.lionel.library_management_v1.dto.user.UserBasicResponse;
import com.lionel.library_management_v1.dto.user.UserFullResponse;
import com.lionel.library_management_v1.dto.user.AdminCreateRequest;
import com.lionel.library_management_v1.service.users.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserFullResponse> getAllUsers(){
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserFullResponse getUser(@PathVariable Integer id){
      return userService.findByID(id);
    }

    @PostMapping("/create-admin")
    public UserBasicResponse createAdmin(@RequestBody AdminCreateRequest user){
        return userService.createAdmin(user);
    }

//    @PostMapping
//    public UserFullResponse createUser(@RequestBody UserRequest user){
//        return userService.save(user);
//    }

//    @PutMapping
//    public  UserResponse updateUser(@RequestBody UserRequest user){
//        return userService.update(user);
//    }
}
