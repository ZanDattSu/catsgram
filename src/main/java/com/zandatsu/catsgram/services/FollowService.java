package com.zandatsu.catsgram.services;

import com.zandatsu.catsgram.dao.FollowDao;
import com.zandatsu.catsgram.model.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FollowService {
    private final FollowDao followDao;

    public FollowService(FollowDao followDao) {
        this.followDao = followDao;
    }

    public List<Post> getFollowFeed(String userId, int max) {
        if (max <= 0) {
            return List.of();
        }
        return followDao.getFollowFeed(userId, max);
    }
}