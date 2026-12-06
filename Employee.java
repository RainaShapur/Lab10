/**
 * Adds a hire year and ID number and
 * figures out years of service, checks whether two employees match by ID
 * 
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */

public class Employee extends Person {
    private int hireYear;
    private String idNum;

    /** Creates an employee who is still onboarding. */
    public Employee() {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Creates an employee.
     * @param name the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum the employee's ID number
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the hire year.
     * @param hireYear the year hired
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }

    /**
     * Gets the hire year.
     * @return the year hired
     */
    public int getHireYear() {
        return hireYear;
    }

    /**
     * Sets the ID number.
     * @param idNum the ID number
     */
    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    /**
     * Gets the ID number.
     * @return the ID number
     */
    public String getIdNum() {
        return idNum;
    }

    /**
     * Calculates years of service.
     * @return CURRENT_YEAR minus the hire year
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Checks if two employees have the same ID number.
     * @param o the object to compare
     * @return true if the ID numbers match
     */
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee) o;
            if (idNum.equalsIgnoreCase(copy.idNum))
                isEqual = true;
        }
        return isEqual;
    }

    /**
     * Returns the name, ID number, hire year, and years of service.
     * @return the employee information
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nID Number: " + idNum
                + "\nYear Hired: " + hireYear + ", Years Of Service: " + getServiceYears();
    }
}
