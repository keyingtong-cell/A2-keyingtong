import java.util.Comparator;

/**
 * Orders visitors by name, then ticket type, then ID.
 *
 * <p>Visitor already has a natural ordering by age through {@code Comparable}.
 * This comparator adds a separate, external ordering by name and ticket type
 * without modifying Visitor, so the natural ordering remains unchanged.</p>
 */
public class VisitorNameTicketComparator implements Comparator<Visitor> {
    /**
     * Compares two visitors by name, then ticket type, then ID.
     *
     * @param first the first visitor
     * @param second the second visitor
     * @return a negative number, zero, or a positive number
     * @throws IllegalArgumentException if either visitor is null
     */
    @Override
    public int compare(Visitor first, Visitor second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Cannot compare a null visitor.");
        }

        int byName = first.getName().compareTo(second.getName());
        if (byName != 0) {
            return byName;
        }

        int byTicket = first.getTicketType().compareTo(second.getTicketType());
        if (byTicket != 0) {
            return byTicket;
        }

        return first.getId().compareTo(second.getId());
    }
}