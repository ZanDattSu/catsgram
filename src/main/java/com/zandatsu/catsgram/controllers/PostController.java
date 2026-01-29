package com.zandatsu.catsgram.controllers;

import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.services.PostService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@Slf4j
public class PostController {
    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public Collection<Post> findPostsByUser(String userId) {
        return postService.findPostsByUser(userId);
    }
}