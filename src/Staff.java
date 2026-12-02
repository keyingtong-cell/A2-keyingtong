/**
 * A park employee with a job title.
 *
 * <p>Staff inherits the common identity fields, getters, validation, and
 * {@code toString()} behaviour from {@link Person}, and adds the employee's
 * position.</p>
 */
public class Staff extends Person {
    private final String position;

    /**
     * Creates a staff member with the supplied position.
     *
     * @param id the staff member's numeric identifier
     * @param name the staff member's name
     * @param age the staff member's age
     * @param position the staff member's job title
     * @throws IllegalArgumentException if the position is null or blank
     */
    public Staff(String id, String name, int age, String position) {
        super(id, name, age);
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position must not be null or blank.");
        }
        this.position = position.trim();
    }

    /**
     * Creates a staff member with the default position "Attendant".
     *
     * @param id the staff member's numeric identifier
     * @param name the staff member's name
     * @param age the staff member's age
     */
    public Staff(String id, String name, int age) {
        this(id, name, age, "Attendant");
    }

    /**
     * Returns this staff member's job title.
     *
     * @return the position
     */
    public String getPosition() {
        return position;
    }

    /**
     * Returns a type-labelled summary of the staff member's details.
     *
     * @return the staff member's ID, name, age, and position
     */
    @Override
    public String toString() {
        return "Staff[" + super.toString() + ", Position=" + position + "]";
    }
}