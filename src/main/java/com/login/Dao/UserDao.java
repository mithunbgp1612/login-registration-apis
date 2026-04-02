package com.login.Dao;

import com.login.Dto.User;
import com.login.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {

    @Autowired
    UserRepo userRepo;

    public User regUser(User user){
       return userRepo.save(user);
    }

}
