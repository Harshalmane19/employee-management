package employee_management.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee_management.model.Employee;

/**
 * REST controller for managing employee resources.
 */
@RestController
@RequestMapping("/api/v1/employees")
public final class EmployeeController {

    /** Number of hardcoded employees returned by the API. */
    private static final int EMPLOYEE_COUNT = 3;

    /**
     * Returns the list of all employees.
     *
     * @return a list of Employee objects
     */
    @GetMapping
    public List<Employee> getEmployees() {
        return Arrays.asList(
            new Employee(1, "Harshal", "DevOps Engineer"),
            new Employee(2, "Akshay", "Java Developer"),
            new Employee(EMPLOYEE_COUNT, "Amit", "Cloud Engineer")
        );
    }
}
