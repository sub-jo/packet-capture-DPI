package com.wrk.pcap.capturing.packet.service.api;

import com.wrk.pcap.capturing.packet.service.CapturingPacketServiceApplication;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

@ActiveProfiles("junit")
@Testcontainers
@DirtiesContext
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@AutoConfigureMockMvc
@SpringBootTest(classes = {CapturingPacketServiceApplication.class},webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class AbstractTestBase {
    private static final String  POSTGRES_DOCKER_IMAGE =  "postgres:17";
    private static final String  POSTGRES_DOCKER_DB_NAME = "packet-dpi";
    private static final String  POSTGRES_DOCKER_DB_USER = "admin";
    private static final String  POSTGRES_DOCKER_DB_PASSWORD = "admin";
    private static final Integer POSTGRES_DB_PORT = 5432;
    private static final Long POSTGRES_DB_TIMEOUT = 60L;
    @Autowired
    protected MockMvc mockMvc;
    protected static final PostgreSQLContainer postgreSQLContainer;
    static {
            postgreSQLContainer = (PostgreSQLContainer) new PostgreSQLContainer(POSTGRES_DOCKER_IMAGE)
                    .withDatabaseName(POSTGRES_DOCKER_DB_NAME)
                    .withUsername(POSTGRES_DOCKER_DB_USER)
                    .withPassword(POSTGRES_DOCKER_DB_PASSWORD)
                    .withEnv("POSTGRESQL_DATABASE", POSTGRES_DOCKER_DB_NAME)
                    .withEnv("POSTGRESQL_USER", POSTGRES_DOCKER_DB_USER)
                    .withEnv("POSTGRESQL_PASSWORD", POSTGRES_DOCKER_DB_PASSWORD)
                    .withExposedPorts(POSTGRES_DB_PORT);
            postgreSQLContainer.setWaitStrategy(Wait.defaultWaitStrategy().withStartupTimeout(Duration.of(POSTGRES_DB_TIMEOUT, ChronoUnit.SECONDS)));
            postgreSQLContainer.start();
    }
    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgreSQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgreSQLContainer::getUsername);
        registry.add("spring.datasource.password", postgreSQLContainer::getPassword);
        registry.add("spring.datasource.driver-class-name", postgreSQLContainer::getDriverClassName);
    }
}
