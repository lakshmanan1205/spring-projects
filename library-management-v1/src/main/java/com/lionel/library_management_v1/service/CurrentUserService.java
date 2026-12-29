package com.lionel.library_management_v1.service;

import com.lionel.library_management_v1.dao.UsersRepository;
import com.lionel.library_management_v1.entity.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {

    private UsersRepository usersRepository;

    public CurrentUserService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }
//    public String getCurrentUserEmail() {
//        return SecurityContextHolder
//                .getContext()
//                .getAuthentication()
//                .getName();
//    }
    public User getAuthorizedUser(){
        String authorizedUserName = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        return usersRepository.findByEmail(authorizedUserName);
    }

}
