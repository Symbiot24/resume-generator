package com.resumegenerator;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.autoconfigure.exclude=" +
                "org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration," +
                "org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration," +
                "org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration",
        "spring.datasource.url=jdbc:mysql://localhost:3306/resume_generator_test",
        "spring.datasource.username=resume_test",
        "spring.datasource.password=local-test-database-password",
        "app.jwt.secret=local-test-jwt-signing-key-with-at-least-32-characters",
        "app.ai.gemini-api-key=local-test-gemini-api-key",
        "app.cors.allowed-origins=http://localhost:3000"
})
class ResumeTailoringApplicationTests {

    @Test
    void contextLoads() {
    }
}
