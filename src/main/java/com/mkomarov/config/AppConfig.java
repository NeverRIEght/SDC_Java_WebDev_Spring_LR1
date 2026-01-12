package com.mkomarov.config;

import com.mkomarov.model.repository.HardDriveNotesRepository;
import com.mkomarov.model.repository.JdbcNotesRepository;
import com.mkomarov.model.repository.NotesRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan("com.mkomarov")
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Value("${repository.type}")
    private String repositoryType;

    @Value("${notefile.name}")
    private String noteFileName;

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl("jdbc:h2:mem:notesdb;DB_CLOSE_DELAY=-1");
        dataSource.setUsername("mkomarov");
        dataSource.setPassword("");
        return dataSource;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public NotesRepository notesRepository(JdbcTemplate jdbcTemplate) {
        if ("db".equals(repositoryType)) {
            return new JdbcNotesRepository(jdbcTemplate);
        } else if ("drive".equals(repositoryType)) {
            return new HardDriveNotesRepository(noteFileName);
        }
        throw new RuntimeException("Unsupported repository type " + repositoryType);
    }
}
