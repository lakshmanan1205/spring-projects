package com.lionel.library_management_v1.service.users;

import com.lionel.library_management_v1.dao.UsersRepository;
import com.lionel.library_management_v1.dto.user.UserBasicResponse;
import com.lionel.library_management_v1.dto.user.UserFullResponse;
import com.lionel.library_management_v1.dto.user.AdminCreateRequest;
import com.lionel.library_management_v1.entity.User;
import com.lionel.library_management_v1.exception.user.UserNotFoundException;
import com.lionel.library_management_v1.service.CurrentUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserService currentUserService;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UsersRepository usersRepository, CurrentUserService currentUserService) {
        this.passwordEncoder = passwordEncoder;
        this.usersRepository = usersRepository;
        this.currentUserService = currentUserService;
    }

    @Override
    public List<UserFullResponse> findAll() {
        List<User> users = usersRepository.findAll();

        ArrayList<UserFullResponse> responsesUsers = new ArrayList<>();
        for(User user : users){
            responsesUsers.add(mapUserFullResponse(user));
        }
        return responsesUsers;
    }

    @Override
    public UserFullResponse findByID(int id) {
        Optional<User> dbUser = usersRepository.findById(id);
        if(dbUser.isEmpty()){
             UserNotFoundException();
        }
        return mapUserFullResponse(dbUser.get());
    }

    @Override
    public UserBasicResponse createAdmin(AdminCreateRequest user) {
        return null;
        // SET RANDOM PASSWORD
        // SET is_registration_status as False
        // UPDATE users TABLE
        // UPDATE DEPOSIT RECORD AND STATUS AS INITIAL_DEPOSIT IN deposits TABLE
        // update users TABLE AS is_registration_status AS true
    }

//    @Override
//    public UserFullResponse save(UserRequest reqUser) {
//        // DECIDE WHETHER REGISTRATION IS COMPLETED OR NOT BASED ON WA
//        // 2. ENCODE THE PASSWORD
//        String encodedPassword =
//                passwordEncoder.encode(reqUser.getPassword());
//        reqUser.setPassword(encodedPassword);
//
//        // 3.CONSTRUCT USER ENTITY
//        // SET IS ACTIVE AND STATUS
//        // WALLET AMOUNT
//        boolean enabled = true;
//        BigDecimal amount = BigDecimal.valueOf(0);
//        User userEntity = new User(null,reqUser.getUserName(), reqUser.getPassword(),reqUser.getEmail(),
//                amount,enabled);
//
//        User dbUser = userRepository.save(userEntity);
//        return mapUserFullResponse(dbUser);
//    }
//
//    @Override
//    public User update(User user) {
//        String encodedPassword =
//                passwordEncoder.encode(user.getPassword());
//
//        user.setPassword(encodedPassword);
//        return userRepository.save(user);
//    }
//
//    @Override
//    public void deleteByID(int id) {
//        userRepository.deleteById(id);
//    }

    private UserFullResponse mapUserFullResponse(User user){
        return new UserFullResponse(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.isRegistrationCompleted(),
                user.isEnabled(),
                user.getInstitutionName(),
                user.getEmployeeId(),
                user.getFacultyVerification(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getCreatedBy() != null ?user.getCreatedBy().getEmail():null,
                user.getUpdatedBy() != null ?user.getUpdatedBy().getEmail():null);
    }

    public void UserNotFoundException(){
        throw new UserNotFoundException();
    }
}
