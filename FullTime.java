/**
 * This adds a yearly salary and prints it as money.
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */

public class FullTime extends Employee {
    private double salary;

    /** Creates a default full-time employee. */
    public FullTime() {
        super();
        salary = 0;
    }

    /**
     * Creates a full-time employee.
     * @param name the employee's name
     * @param hireYear the year hired
     * @param idNum the ID number
     * @param salary the yearly salary
     */
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Sets the salary.
     * @param salary the yearly salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Gets the salary.
     * @return the yearly salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Returns the employee information and salary.
     * @return the full-time employee information
     */
    @Override
    public String toString() {
        return super.toString() + "\nSalary: " + String.format("$%,.2f", salary);
    }
}
