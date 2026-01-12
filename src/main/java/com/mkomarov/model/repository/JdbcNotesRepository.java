package com.mkomarov.model.repository;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.jdbc.core.JdbcTemplate;

public class JdbcNotesRepository implements NotesRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcNotesRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void initDatabaseConnection() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS notes " +
                "(id INT AUTO_INCREMENT, " +
                "title VARCHAR(255), " +
                "body TEXT)");

        addNote("First Note", "New note in H2");
    }

    @PreDestroy
    public void destroyDatabaseConnection() {
        jdbcTemplate.execute("DROP TABLE IF EXISTS notes");
    }

    private void addNote(String title, String body) {
        jdbcTemplate.update("INSERT INTO notes " +
                        "(title, body) " +
                        "VALUES (?, ?)",
                title, body);
    }

    @Override
    public String getTitle() {
        return jdbcTemplate.query("SELECT title FROM notes",
                (rs, rowNum) -> rs.getString("title"))
                .getFirst();
    }

    @Override
    public String getBody() {
        return jdbcTemplate.query("SELECT body FROM notes",
                (rs, rowNum) -> rs.getString("body"))
                .getFirst();
    }
}
