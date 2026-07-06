package com.example.demo.repository;

import com.example.demo.model.entity.UserEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@Repository
public class UserRepositoryImpl implements UserRepository{
    private final JdbcTemplate jdbcTemplate;

    public UserRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<UserEntity> findByEmail(String email) {
        System.out.println(email);
        try {
            UserEntity user = jdbcTemplate.queryForObject(
                    "SELECT * FROM "
                            + UserEntity.TABLE_NAME
                            + " WHERE email = ?",
                    new UserEntityRowMapper(),
                    email
            );
            return Optional.ofNullable(user);
        } catch (DataAccessException e) {
            return Optional.empty();
        }
    }

    private static class UserEntityRowMapper implements RowMapper<UserEntity> {

        @Override
        public UserEntity mapRow(ResultSet rs, int rowNum) throws SQLException {

            UserEntity user = new UserEntity();

            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            user.setStatus(rs.getString("status"));

            Timestamp created = rs.getTimestamp("created_at");
            if (created != null) {
                user.setCreatedAt(created.toLocalDateTime());
            }

            Timestamp updated = rs.getTimestamp("updated_at");
            if (updated != null) {
                user.setUpdatedAt(updated.toLocalDateTime());
            }

            return user;
        }
    }

    @Override
    public boolean existsByName(String name) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE name = ?",
                Integer.class,
                name
        );
        return count != null && count > 0;
    }

    @Override
    public boolean existsByEmail(String email) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE email = ?",
                Integer.class,
                email
        );
        return count != null && count > 0;
    }

    @Override
    public void save(UserEntity user) {
        jdbcTemplate.update(
                "INSERT INTO users(name, email, password, role, status) VALUES (?, ?, ?, ?, ?)",
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getRole(),
                user.getStatus()
        );
    }

    @Override
    public List<UserEntity> getIntervieweeList() {
        String sql = """
            SELECT *
            FROM users
            WHERE role = 'INTERVIEWEE'
            ORDER BY name ASC
            """;

        return jdbcTemplate.query(sql, new UserEntityRowMapper());
    }
}
