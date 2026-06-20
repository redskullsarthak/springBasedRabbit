package com.WorldcupEmailSender.Services.InternalAPI;

import com.WorldcupEmailSender.models.DAOS.UsersDao;
import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UsersDao usersDao;
    public UserService(UsersDao usersDao){
        this.usersDao=usersDao;
    }
    public String addUser(Users user){
        if(user == null) {
            return "User object cannot be null";
        }
        if(user.getEmail() == null || user.getEmail().isBlank()) {
            return "Email cannot be null or blank";
        }
        if(!usersDao.existsByEmail(user.getEmail())) {
           usersDao.save(user);
           return "ADDED USER";
       }
       return "THIS email ALREADY EXIST";
    }
    public Users getUser(Long userId) {
        if(userId == null) {
            return null;
        }
        return usersDao.findById(userId).orElse(null);
    }
    public Users getUserByName(String userName) {
        if(userName == null || userName.isBlank()) {
            return null;
        }
        return usersDao.findByName(userName).orElse(null);
    }
}
