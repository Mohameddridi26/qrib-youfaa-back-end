package pfa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "pfa.Repository")
@EnableTransactionManagement
public class PfaApplication {
    public static void main(String[] args) {
        SpringApplication.run(PfaApplication.class, args);
    }
}