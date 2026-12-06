/**
 * An adjunct employee paid by the hour.
 * 
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */


public class Adjunct extends Employee {
    private double hours;
    private double hrRate;

    /**
     * Creates an adjunct employee.
     * @param name the employee's name
     * @param hireYear the year hired
     * @param idNum the ID number
     * @param hours the hours worked
     * @param hrRate the hourly rate
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Calculates the salary.
     * @return hours times the hourly rate
     */
    public double getSalary() {
        return hours * hrRate;
    }

    /**
     * Returns the employee information, hours, rate, and salary.
     * @return the adjunct employee information
     */
    @Override
    public String toString() {
        return super.toString() + "\nHours: " + hours
                + ", Hourly Rate: " + String.format("%.2f", hrRate)
                + ", Salary: " + String.format("$%,.2f", getSalary());
    }
}
