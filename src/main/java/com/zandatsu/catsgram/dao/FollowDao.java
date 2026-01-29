package com.zandatsu.catsgram.dao;

import com.zandatsu.catsgram.model.Post;

import java.util.List;

public interface FollowDao {
    List<Post> gelFollowFeed(String userId, int max);
}
