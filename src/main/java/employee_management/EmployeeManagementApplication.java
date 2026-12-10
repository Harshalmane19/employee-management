package employee_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Employee Management Spring Boot application.
 */
@SpringBootApplication
public final class EmployeeManagementApplication {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private EmployeeManagementApplication() {
    }

    /**
     * Main method that bootstraps the Spring Boot application.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }
}
