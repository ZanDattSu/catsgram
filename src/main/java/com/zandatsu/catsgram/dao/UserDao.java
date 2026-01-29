package com.zandatsu.catsgram.dao;

import com.zandatsu.catsgram.model.User;

import java.util.Optional;

public interface UserDao {
    Optional<User> findUserById(String id);
}
