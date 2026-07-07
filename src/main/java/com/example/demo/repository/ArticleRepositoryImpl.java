package com.example.demo.repository;

import com.example.demo.model.entity.ArticleEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArticleRepositoryImpl implements ArticleRepository {

    private final JdbcTemplate jdbcTemplate;

    public ArticleRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<ArticleEntity> getAll() {
        String sql = """
                SELECT
                    a.id,
                    a.title,
                    a.status,
                    a.published_at,
                    writer.name AS writer_name,
                    interviewee.name AS interviewee_name
                FROM articles a
                LEFT JOIN users writer
                    ON a.writer_id = writer.id
                LEFT JOIN users interviewee
                    ON a.interviewee_id = interviewee.id
                ORDER BY a.created_at DESC
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ArticleEntity article = new ArticleEntity();

            article.setId(rs.getLong("id"));
            article.setTitle(rs.getString("title"));
            article.setStatus(rs.getString("status"));

            if (rs.getTimestamp("published_at") != null) {
                article.setPublishedAt(
                        rs.getTimestamp("published_at").toLocalDateTime()
                );
            }

            article.setWriterName(rs.getString("writer_name"));
            article.setIntervieweeName(rs.getString("interviewee_name"));

            return article;
        });
    }
    @Override
    public ArticleEntity getById(Long id) {
        String sql = """
            SELECT
                a.id,
                a.title,
                a.summary,
                a.content,
                a.writer_id,
                a.interviewee_id,
                a.status,
                a.published_at,
                a.created_at,
                a.updated_at,
                writer.name AS writer_name,
                interviewee.name AS interviewee_name
            FROM articles a
            LEFT JOIN users writer
                ON a.writer_id = writer.id
            LEFT JOIN users interviewee
                ON a.interviewee_id = interviewee.id
            WHERE a.id = ?
            """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            ArticleEntity article = new ArticleEntity();

            article.setId(rs.getLong("id"));
            article.setTitle(rs.getString("title"));
            article.setSummary(rs.getString("summary"));
            article.setContent(rs.getString("content"));
            article.setWriterId(rs.getLong("writer_id"));
            article.setIntervieweeId(rs.getLong("interviewee_id"));
            article.setStatus(rs.getString("status"));

            if (rs.getTimestamp("published_at") != null) {
                article.setPublishedAt(rs.getTimestamp("published_at").toLocalDateTime());
            }

            if (rs.getTimestamp("created_at") != null) {
                article.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            }

            if (rs.getTimestamp("updated_at") != null) {
                article.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
            }

            article.setWriterName(rs.getString("writer_name"));
            article.setIntervieweeName(rs.getString("interviewee_name"));

            return article;
        }, id);
    }

    @Override
    public void create(ArticleEntity article) {

        String sql = """
            INSERT INTO articles (
                title,
                summary,
                content,
                writer_id,
                interviewee_id,
                status,
                created_at,
                updated_at
            )
            VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW())
            """;

        jdbcTemplate.update(
                sql,
                article.getTitle(),
                article.getSummary(),
                article.getContent(),
                article.getWriterId(),
                article.getIntervieweeId(),
                article.getStatus()
        );
    }

    @Override
    public void updateById(ArticleEntity article) {

        String sql = """
            UPDATE articles
            SET
                title = ?,
                summary = ?,
                content = ?,
                interviewee_id = ?,
                updated_at = NOW()
            WHERE id = ?
            """;

        jdbcTemplate.update(
                sql,
                article.getTitle(),
                article.getSummary(),
                article.getContent(),
                article.getIntervieweeId(),
                article.getId()
        );
    }

    @Override
    public void deleteById(Long id) {

        String sql = """
            DELETE FROM articles
            WHERE id = ?
            """;

        jdbcTemplate.update(sql, id);
    }
}