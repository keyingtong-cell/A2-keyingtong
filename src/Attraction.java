import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Holds the state and operator management shared by every attraction.
 *
 * <p>Ride and Show both need an identifier, a name, a batch size, a waiting
 * line, a visit history, an operator, and a cycle counter. Those common parts
 * are defined here once. The class is abstract because the park only contains
 * concrete attractions such as Ride and Show, not a generic Attraction.</p>
 */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int batchSize;
    private final Queue<Visitor> waitingLine;
    private final List<Visitor> visitHistory;
    private Staff operator;
    private int cycleCount;

    /**
     * Creates an attraction and prepares its shared collections.
     *
     * @param id the unique attraction identifier
     * @param name the attraction name
     * @param batchSize the maximum number of visitors served per cycle
     * @throws IllegalArgumentException if the ID or name is blank, or the batch
     *         size is not positive
     */
    protected Attraction(String id, String name, int batchSize) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction ID must not be null or blank.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name must not be null or blank.");
        }
        if (batchSize <= 0) {
            throw new IllegalArgumentException("Batch size must be greater than zero.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.batchSize = batchSize;
        this.waitingLine = new ArrayDeque<>();
        this.visitHistory = new ArrayList<>();
    }

    /**
     * Returns the unique attraction identifier.
     *
     * @return the identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the attraction name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the maximum number of visitors served in one cycle.
     *
     * @return the batch size
     */
    public int getBatchSize() {
        return batchSize;
    }

    /**
     * Returns how many cycles this attraction has completed.
     *
     * @return the cycle count
     */
    public int getCycleCount() {
        return cycleCount;
    }

    /**
     * Returns the staff member currently operating this attraction.
     *
     * @return the operator, or null when no operator is assigned
     */
    public Staff getOperator() {
        return operator;
    }

    /**
     * Assigns a staff member to operate this attraction.
     *
     * <p>If the same staff member is already assigned, no change is made and
     * the method reports that fact.</p>
     *
     * @param operator the staff member to assign
     * @throws IllegalArgumentException if the operator is null
     */
    public void assignOperator(Staff operator) {
        if (operator == null) {
            throw new IllegalArgumentException("Operator must not be null.");
        }
        if (this.operator != null && this.operator.equals(operator)) {
            System.out.println(operator.getName() + " is already the operator of " + name + ".");
            return;
        }

        this.operator = operator;
        System.out.println(operator.getName() + " now operates " + name + ".");
    }

    /**
     * Removes the current operator, if one is assigned.
     *
     * @return the removed operator, or null when there was no operator
     */
    public Staff removeOperator() {
        if (operator == null) {
            System.out.println("No operator is assigned to " + name + ".");
            return null;
        }

        Staff removed = operator;
        operator = null;
        System.out.println(removed.getName() + " no longer operates " + name + ".");
        return removed;
    }

    /**
     * Returns a one-line summary of the attraction.
     *
     * <p>The concrete class name is included, so Ride and Show inherit this
     * method and automatically print Ride[...] or Show[...] without overriding
     * it.</p>
     *
     * @return the attraction summary
     */
    @Override
    public String toString() {
        String operatorName = operator == null ? "none" : operator.getName();
        return getClass().getSimpleName() + "[ID=" + id
                + ", Name=" + name
                + ", Batch=" + batchSize
                + ", Operator=" + operatorName
                + ", Cycles=" + cycleCount + "]";
    }
}