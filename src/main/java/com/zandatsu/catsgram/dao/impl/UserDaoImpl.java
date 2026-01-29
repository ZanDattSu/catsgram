package com.zandatsu.catsgram.dao.impl;

import com.zandatsu.catsgram.dao.UserDao;
import com.zandatsu.catsgram.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
public class UserDaoImpl implements UserDao {
    private final JdbcTemplate jdbcTemplate;

    public UserDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<User> findUserById(String id) {
        SqlRowSet userRow = jdbcTemplate.queryForRowSet("""
                SELECT *
                FROM cat_user
                WHERE id = ?
                """, id);
        if (userRow.next()) {
            String userId = userRow.getString("id");
            String username = userRow.getString("username");
            String nickname = userRow.getString("nickname");

            log.info("Найден пользователь: {} {}", userId, nickname);

            User user = new User(id, username, nickname);
            user.setId(id);
            return Optional.of(user);
        } else {
            log.info("Пользователь с идентификатором {} не найден.", id);
            return Optional.empty();
        }
    }
}
