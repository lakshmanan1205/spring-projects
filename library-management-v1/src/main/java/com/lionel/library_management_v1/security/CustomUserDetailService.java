package com.lionel.library_management_v1.security;

import com.lionel.library_management_v1.dao.UsersRepository;
import com.lionel.library_management_v1.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> dbUser = Optional.ofNullable(usersRepository.findByEmail(username));
        if(dbUser.isEmpty()){
            throw new UsernameNotFoundException("User Email not found");
        }
        User user = dbUser.get();
        return null;
    }
}
