/**
 * A park visitor with a ticket type, ordered naturally by age.
 *    
 * 
 * <p>Visitors are sorted by age in ascending order. When two visitors have the
 * same age, their IDs are compared so that the ordering is deterministic and
 * consistent with equals().</p>
 */ 
public class Visitor extends Person implements Comparable<Visitor> {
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
     * Orders visitors by age, then by ID when the ages are equal.
     *
     * <p>Visitors are ordered from youngest to oldest. If two visitors have the
     * same age, the visitor with the smaller ID comes first. The ID is used as
     * the tie-breaker because equals() treats visitors with different IDs as
     * different people; returning zero for equal ages alone would make
     * compareTo() inconsistent with equals() and could cause a TreeSet to
     * discard distinct visitors.</p>
     *
     * @param other the visitor to compare with
     * @return a negative number if this visitor comes first, zero if both
     *         visitors have the same age and ID, or a positive number if this
     *         visitor comes later
     * @throws IllegalArgumentException if the other visitor is null
     */
    @Override
    public int compareTo(Visitor other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot compare a visitor with null.");
        }
        if (getAge() < other.getAge()) {
            return -1;
        }
        if (getAge() > other.getAge()) {
            return 1;
        }
        return getId().compareTo(other.getId());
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