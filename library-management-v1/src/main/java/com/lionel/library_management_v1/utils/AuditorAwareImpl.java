package com.lionel.library_management_v1.utils;

import com.lionel.library_management_v1.dao.UsersRepository;
import com.lionel.library_management_v1.entity.User;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImpl implements AuditorAware<Integer> {
    private UsersRepository usersRepository;

    public AuditorAwareImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public Optional<Integer> getCurrentAuditor() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || !auth.isAuthenticated()){
            return Optional.ofNullable(null);
        }
        Object principal = auth.getPrincipal();
        String userName = ((UserDetails)principal).getUsername();
        System.out.println("lakshmanan : "+auth.getPrincipal());
        User user = usersRepository.findByEmail(auth.getName());
        return Optional.ofNullable(user.getId());
    }
}
