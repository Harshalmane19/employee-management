package employee_management.model;

/**
 * Represents an employee entity with an ID, name, and role.
 */
public final class Employee {

    /** Unique identifier of the employee. */
    private final int id;

    /** Full name of the employee. */
    private final String name;

    /** Job role of the employee. */
    private final String role;

    /**
     * Constructs an Employee with the given attributes.
     *
     * @param id   the unique identifier
     * @param name the full name
     * @param role the job role
     */
    public Employee(final int id, final String name, final String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    /**
     * Returns the employee ID.
     *
     * @return the ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the employee name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the employee role.
     *
     * @return the role
     */
    public String getRole() {
        return role;
    }
}
