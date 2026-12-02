/**
 * A park employee with a job title.
 *
 * <p>Staff inherits the common identity fields, getters, validation, and
 * {@code toString()} behaviour from {@link Person}, and can inspect any
 * facility that implements {@link Inspectable}.</p>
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
     * Inspects any facility that implements {@link Inspectable}.
     *
     * <p>The target is closed before the result is recorded, then reopened in a
     * {@code finally} block. This guarantees that the facility is reopened even
     * if recording the result throws an exception; otherwise it could remain
     * CLOSED forever.</p>
     *
     * <p>Because the parameter type is the interface, this method accepts both
     * a {@link Ride} and a {@link Toilet}.</p>
     *
     * @param target the facility to inspect
     * @param result the inspection outcome
     * @throws IllegalArgumentException if the target is null or the result is
     *         null or blank
     * @throws IllegalStateException if the target cannot start, record, or
     *         finish the inspection
     */
    public void performInspection(Inspectable target, String result) {
        if (target == null) {
            throw new IllegalArgumentException("Inspection target must not be null.");
        }
        if (result == null || result.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspection result must not be null or blank.");
        }

        System.out.println(getName() + " begins an inspection.");
        target.startInspection();

        try {
            System.out.println("During inspection: " + target.getInspectionStatus());
            target.recordInspectionResult(result);
        } finally {
            target.finishInspection();
        }

        System.out.println("After inspection: " + target.getInspectionStatus());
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