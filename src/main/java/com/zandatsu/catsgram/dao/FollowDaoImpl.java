package com.zandatsu.catsgram.dao;

import com.zandatsu.catsgram.model.Post;
import com.zandatsu.catsgram.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FollowDaoImpl implements FollowDao {
    private final JdbcTemplate jdbcTemplate;

    public FollowDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Post> getFollowFeed(String userId, int max) {
        String sql = """
                SELECT p.id,
                       p.description,
                       p.photo_url,
                       p.creation_date,
                       u.id AS author_id,
                       u.username,
                       u.nickname
                FROM cat_follow AS f
                JOIN cat_post AS p ON p.author_id = f.sub_id
                JOIN cat_user AS u ON u.id = p.author_id
                WHERE f.author_id = ?
                ORDER BY p.creation_date DESC
                LIMIT ?
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            User author = new User(
                    rs.getString("author_id"),
                    rs.getString("username"),
                    rs.getString("nickname")
            );
            return new Post(
                    rs.getInt("id"),
                    author,
                    rs.getDate("creation_date").toLocalDate(),
                    rs.getString("description"),
                    rs.getString("photo_url")
            );
        }, userId, max);
    }
}
