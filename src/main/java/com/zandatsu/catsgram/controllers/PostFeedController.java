package com.zandatsu.catsgram.controllers;

import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.services.FollowService;
import com.zandatsu.catsgram.services.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
public class PostFeedController {
    private final PostService postService;
    private final FollowService followService;

    public PostFeedController(PostService postService, FollowService followService) {
        this.postService = postService;
        this.followService = followService;
    }

    @GetMapping("/feed/{authorId}")
    public Collection<Post> findPostsByUser(@PathVariable String authorId) {
        return postService.findPostsByUser(authorId);
    }

    @GetMapping("/feed")
    public List<Post> getFollowFeed(@RequestParam String userId, @RequestParam(defaultValue = "10") int max) {
        return followService.getFollowFeed(userId, max);
    }

}