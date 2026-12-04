import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/**
 * Holds the state, operator management, waiting-line operations, visit
 * history, and the shared run-cycle template for every attraction.
 *
 * <p>Ride and Show share this state and workflow. The only part that differs is
 * the rule deciding whether an attraction may run, which subclasses provide
 * through {@link #getCannotRunReason()}.</p>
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
     * Adds a visitor to the back of the waiting line.
     *
     * @param visitor the visitor joining the line
     * @throws IllegalArgumentException if the visitor is null
     */
    public void joinWaitingLine(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }

        waitingLine.offer(visitor);
        System.out.println(visitor.getName() + " joined the line at " + name
                + " (waiting: " + waitingLine.size() + ").");
    }

    /**
     * Removes and returns the visitor at the front of the waiting line.
     *
     * @return the next visitor, or null when the line is empty
     */
    public Visitor removeNextVisitor() {
        if (waitingLine.isEmpty()) {
            System.out.println("No visitor can leave the line at " + name
                    + " because the line is empty.");
            return null;
        }

        Visitor visitor = waitingLine.poll();
        System.out.println(visitor.getName() + " left the front of the line at " + name + ".");
        return visitor;
    }

    /**
     * Displays every waiting visitor in arrival order.
     */
    public void displayWaitingLine() {
        System.out.println("Waiting line at " + name + " (" + waitingLine.size() + "):");
        if (waitingLine.isEmpty()) {
            System.out.println("  [empty]");
            return;
        }

        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.println("  " + position + ". " + visitor);
            position++;
        }
    }

    /**
     * Returns the number of visitors currently waiting in line.
     *
     * @return the waiting-line size
     */
    public int getWaitingCount() {
        return waitingLine.size();
    }

    /**
     * Returns a copy of the waiting line in arrival order.
     *
     * <p>The returned list is a snapshot, not the internal queue. Callers may
     * modify it without affecting the attraction's stored state.</p>
     *
     * @return a new list containing the waiting visitors
     */
    public List<Visitor> getWaitingVisitors() {
        return new ArrayList<>(waitingLine);
    }

    /**
     * Records a visitor in the visit history.
     *
     * <p>A repeat visit creates another record, so the same visitor may appear
     * more than once.</p>
     *
     * @param visitor the visitor being served
     * @throws IllegalArgumentException if the visitor is null
     */
    public void recordServedVisitor(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }

        visitHistory.add(visitor);
        System.out.println("Recorded " + visitor.getName()
                + " in the visit history of " + name + ".");
    }

    /**
     * Checks whether a visitor is present in the visit history.
     *
     * <p>The check uses the equality rule inherited from {@link Person}: two
     * visitors represent the same person when they have the same concrete type
     * and the same ID.</p>
     *
     * @param visitor the visitor to look for
     * @return true when the visitor appears in the history
     * @throws IllegalArgumentException if the visitor is null
     */
    public boolean hasServed(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }

        boolean found = visitHistory.contains(visitor);
        System.out.println("History check at " + name + ": " + visitor.getName()
                + (found ? " is present." : " is not present."));
        return found;
    }

    /**
     * Returns the number of records in the visit history.
     *
     * <p>A repeat visit adds another record, so this is also the number of
     * visitor seats served.</p>
     *
     * @return the history size
     */
    public int getHistoryCount() {
        return visitHistory.size();
    }

    /**
     * Returns a copy of the visit history in service order.
     *
     * <p>The returned list is a snapshot, not the internal list. Callers may
     * sort or modify it without affecting the attraction's stored state.</p>
     *
     * @return a new list containing the visit history
     */
    public List<Visitor> getVisitHistory() {
        return new ArrayList<>(visitHistory);
    }

    /**
     * Displays the visit history in service order.
     */
    public void displayVisitHistory() {
        System.out.println("Visit history at " + name + " in service order:");
        printHistory(visitHistory);
    }

    /**
     * Displays the visit history ordered by age without changing the stored
     * service order.
     */
    public void displayVisitHistoryByAge() {
        List<Visitor> ordered = new ArrayList<>(visitHistory);
        Collections.sort(ordered);
        System.out.println("Visit history at " + name + " ordered by age:");
        printHistory(ordered);
    }

    /**
     * Displays the visit history ordered by name, then ticket type, without
     * changing the stored service order.
     */
    public void displayVisitHistoryByNameAndTicket() {
        List<Visitor> ordered = new ArrayList<>(visitHistory);
        Collections.sort(ordered, new VisitorNameTicketComparator());
        System.out.println("Visit history at " + name + " ordered by name, then ticket type:");
        printHistory(ordered);
    }

    /**
     * Prints history records with numbering, or [empty] when there are none.
     *
     * @param visitors the history records to print
     */
    private void printHistory(List<Visitor> visitors) {
        if (visitors.isEmpty()) {
            System.out.println("  [empty]");
            return;
        }

        int position = 1;
        for (Visitor visitor : visitors) {
            System.out.println("  " + position + ". " + visitor);
            position++;
        }
    }

    /**
     * Runs one cycle using the shared template.
     *
     * <p>The operator check, batch limit, history recording, cycle counter, and
     * reporting are identical for every attraction. Only the refusal rule is
     * supplied by the concrete subclass through
     * {@link #getCannotRunReason()}.</p>
     *
     * @return the number of visitors served in this cycle
     */
    public final int runCycle() {
        if (operator == null) {
            System.out.println(name + " refused to run: no operator is assigned.");
            return 0;
        }

        String reason = getCannotRunReason();
        if (reason != null) {
            System.out.println(name + " refused to run: " + reason + ".");
            return 0;
        }

        List<Visitor> served = new ArrayList<>();
        // The two conditions cap this batch at batchSize and stop before polling an empty queue.
        while (served.size() < batchSize && !waitingLine.isEmpty()) {
            Visitor visitor = waitingLine.poll();
            visitHistory.add(visitor);
            served.add(visitor);
        }

        cycleCount++;
        System.out.println(name + " completed cycle " + cycleCount + ".");
        if (served.isEmpty()) {
            System.out.println("  The cycle ran with an empty batch and still counts.");
        } else {
            System.out.println("  Served " + served.size()
                    + " visitor(s) from the front of the line:");
            for (Visitor visitor : served) {
                System.out.println("    - " + visitor);
            }
        }

        return served.size();
    }

    /**
     * Returns the reason this attraction cannot run right now.
     *
     * @return a refusal reason, or null when the attraction may run
     */
    protected abstract String getCannotRunReason();

    /**
     * Restores an operator while loading a backup.
     *
     * <p>Package-private because this restore path is only for ParkIO; normal
     * callers should use assignOperator().</p>
     *
     * @param operator the operator to restore
     */
    void restoreOperator(Staff operator) {
        this.operator = operator;
    }

    /**
     * Restores one waiting visitor while loading a backup.
     *
     * <p>Package-private because this restore path is only for ParkIO.</p>
     *
     * @param visitor the waiting visitor to restore
     */
    void restoreWaitingVisitor(Visitor visitor) {
        waitingLine.offer(visitor);
    }

    /**
     * Restores one history record while loading a backup.
     *
     * <p>Package-private because this restore path is only for ParkIO.</p>
     *
     * @param visitor the history visitor to restore
     */
    void restoreHistoryVisitor(Visitor visitor) {
        visitHistory.add(visitor);
    }

    /**
     * Restores the saved cycle count while loading a backup.
     *
     * <p>Package-private because this restore path is only for ParkIO.</p>
     *
     * @param cycleCount the saved cycle count
     * @throws IllegalArgumentException if the cycle count is negative
     */
    void restoreCycleCount(int cycleCount) {
        if (cycleCount < 0) {
            throw new IllegalArgumentException("Cycle count must not be negative.");
        }
        this.cycleCount = cycleCount;
    }

    /**
     * Returns a one-line summary of the attraction.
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
                + ", Waiting=" + waitingLine.size()
                + ", History=" + visitHistory.size()
                + ", Cycles=" + cycleCount + "]";
    }
} 