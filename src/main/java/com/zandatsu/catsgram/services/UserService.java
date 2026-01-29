package com.zandatsu.catsgram.services;

import com.zandatsu.catsgram.dao.UserDao;
import com.zandatsu.catsgram.model.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public Optional<User> findUserById(String id) {
        return userDao.findUserById(id);
    }
}
