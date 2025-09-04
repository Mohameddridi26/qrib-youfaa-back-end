package pfa.Controller;

import pfa.Entity.Article;
import pfa.Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private DataSource dataSource;
    
    @Autowired
    private ArticleRepository articleRepository;

    @GetMapping("/status")
    public String testConnection() {
        try (Connection connection = dataSource.getConnection()) {
            return String.format(
                "Application is running! Database: %s, Connection valid: %b, Article count: %d",
                connection.getMetaData().getDatabaseProductName(),
                connection.isValid(2),
                articleRepository.count()
            );
        } catch (SQLException e) {
            return "Error connecting to database: " + e.getMessage();
        }
    }
    
    @GetMapping("/articles")
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }
    
    @GetMapping("/tables")
    public List<String> listTables() {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        return jdbcTemplate.queryForList(
            "SHOW TABLES", 
            String.class
        );
    }
}
