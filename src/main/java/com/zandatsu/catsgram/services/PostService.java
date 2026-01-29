package com.zandatsu.catsgram.services;

import com.zandatsu.catsgram.dao.PostDao;
import com.zandatsu.catsgram.exceptions.UserNotFoundException;
import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.model.User;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class PostService {
    public static final String DESC = "desc";
    private final PostDao postDao;
    private final UserService userService;

    public PostService(PostDao postDao, UserService userService) {
        this.postDao = postDao;
        this.userService = userService;
    }

    public Collection<Post> findPostsByUser(String authorId) {
        User user = userService.findUserById(authorId)
                .orElseThrow(() -> new UserNotFoundException(
                        String.format("Пользователь c id = %s не найден", authorId)
                ));
        return postDao.findPostsByUser(user);
    }

    public Collection<Post> findPostsByUser(String authorId, Integer size, String sort) {
        return findPostsByUser(authorId).stream()
                .sorted((p1, p2) -> compare(sort, p1, p2))
                .limit(size)
                .toList();
    }

    private static int compare(String sort, Post p0, Post p1) {
        int comp = p0.getCreationDate().compareTo(p1.getCreationDate());
        if (sort.equals(DESC)) {
            comp *= -1;
        }
        return comp;
    }
}
