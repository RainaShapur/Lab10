/** 
 * Stores a person's name and prints it.
 * @author Raina Shapur
 * @version v1.0
 * @since 2026-12-06
 */

public class Person {
    private String name;
    public static final int CURRENT_YEAR = 2026;

    /** Creates a person with no name yet. */
    public Person() {
        name = "No name yet";
    }

    /**
     * Creates a person with a name.
     * @param name the person's name
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * Sets the name.
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's name.
     * @return "Name: " and the name
     */
    @Override
    public String toString() {
        return "Name: " + name;
    }
}
