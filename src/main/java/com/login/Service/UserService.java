package com.login.Service;

import com.login.Dao.UserDao;
import com.login.Dto.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserDao userDao;

    public User regUser(User user){
        return userDao.regUser(user);
    }
}
