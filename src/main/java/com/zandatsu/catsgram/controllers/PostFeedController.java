package com.zandatsu.catsgram.controllers;

import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.services.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class PostFeedController {
    private final PostService postService;

    public PostFeedController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/feed/{authorId}")
    public Collection<Post> findPostsByUser(@PathVariable String authorId) {
        return postService.findPostsByUser(authorId);
    }

}