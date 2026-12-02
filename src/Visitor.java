/**
 * A park visitor with a ticket type.
 *
 * <p>Visitor inherits the common identity fields, getters, validation, and
 * {@code toString()} behaviour from {@link Person}, and adds the visitor's
 * ticket type.</p>
 */
public class Visitor extends Person {
    private final String ticketType;

    /**
     * Creates a visitor with the supplied ticket type.
     *
     * @param id the visitor's numeric identifier
     * @param name the visitor's name
     * @param age the visitor's age
     * @param ticketType the visitor's ticket type
     * @throws IllegalArgumentException if the ticket type is null or blank
     */
    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);
        if (ticketType == null || ticketType.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticket type must not be null or blank.");
        }
        this.ticketType = ticketType.trim();
    }

    /**
     * Creates a visitor with the default ticket type "Day Pass".
     *
     * @param id the visitor's numeric identifier
     * @param name the visitor's name
     * @param age the visitor's age
     */
    public Visitor(String id, String name, int age) {
        this(id, name, age, "Day Pass");
    }

    /**
     * Returns this visitor's ticket type.
     *
     * @return the ticket type
     */
    public String getTicketType() {
        return ticketType;
    }

    /**
     * Returns a type-labelled summary of the visitor's details.
     *
     * @return the visitor's ID, name, age, and ticket type
     */
    @Override
    public String toString() {
        return "Visitor[" + super.toString() + ", Ticket=" + ticketType + "]";
    }
}