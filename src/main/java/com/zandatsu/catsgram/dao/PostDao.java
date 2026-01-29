package com.zandatsu.catsgram.dao;

import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.model.User;

import java.util.Collection;

public interface PostDao {
    Collection<Post> findPostsByUser(User user);
}
