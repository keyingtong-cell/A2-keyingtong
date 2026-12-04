import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

/**
 * Holds all shared state and the run-cycle template for every attraction.
 */
public abstract class Attraction {
    private static final int DEFAULT_PRICE = 0;
    private static final int DEFAULT_MIN_AGE = 0;
    private static final int DEFAULT_MAX_AGE = 0;

    private final String id;
    private final String name;
    private final int batchSize;
    private final int ticketPrice;
    private final int minimumAge;
    private final int maximumAge;
    private final Queue<Visitor> waitingLine;
    private final List<Visitor> visitHistory;
    private Staff operator;
    private int cycleCount;

    /**
     * Creates an attraction with default price and age limits.
     */
    protected Attraction(String id, String name, int batchSize) {
        this(id, name, batchSize, DEFAULT_PRICE, DEFAULT_MIN_AGE, DEFAULT_MAX_AGE);
    }

    /**
     * Creates an attraction with default maximum age.
     */
    protected Attraction(String id, String name, int batchSize,
            int ticketPrice, int minimumAge) {
        this(id, name, batchSize, ticketPrice, minimumAge, DEFAULT_MAX_AGE);
    }

    /**
     * Creates an attraction with explicit price and age limits.
     *
     * @param id the unique identifier
     * @param name the attraction name
     * @param batchSize the maximum visitors served per cycle
     * @param ticketPrice the ticket price
     * @param minimumAge the minimum age, or 0 for no minimum
     * @param maximumAge the maximum age, or 0 for no maximum
     * @throws IllegalArgumentException if an argument is invalid
     */
    protected Attraction(String id, String name, int batchSize,
            int ticketPrice, int minimumAge, int maximumAge) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction ID must not be null or blank.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name must not be null or blank.");
        }
        if (batchSize <= 0) {
            throw new IllegalArgumentException("Batch size must be greater than zero.");
        }
        if (ticketPrice < 0) {
            throw new IllegalArgumentException("Ticket price must not be negative.");
        }
        if (minimumAge < 0) {
            throw new IllegalArgumentException("Minimum age must not be negative.");
        }
        if (maximumAge < 0) {
            throw new IllegalArgumentException("Maximum age must not be negative.");
        }
        if (maximumAge > 0 && maximumAge < minimumAge) {
            throw new IllegalArgumentException(
                    "Maximum age must not be less than minimum age.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.batchSize = batchSize;
        this.ticketPrice = ticketPrice;
        this.minimumAge = minimumAge;
        this.maximumAge = maximumAge;
        this.waitingLine = new ArrayDeque<>();
        this.visitHistory = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public int getMinimumAge() {
        return minimumAge;
    }

    public int getMaximumAge() {
        return maximumAge;
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public Staff getOperator() {
        return operator;
    }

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

    public void joinWaitingLine(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }
        if (visitor.getAge() < minimumAge) {
            System.out.println(visitor.getName() + " cannot join the line at "
                    + name + ": minimum age is " + minimumAge + ".");
            return;
        }
        if (maximumAge > 0 && visitor.getAge() > maximumAge) {
            System.out.println(visitor.getName() + " cannot join the line at "
                    + name + ": maximum age is " + maximumAge + ".");
            return;
        }

        waitingLine.offer(visitor);
        System.out.println(visitor.getName() + " joined the line at " + name
                + " (waiting: " + waitingLine.size() + ").");
    }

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

    public int getWaitingCount() {
        return waitingLine.size();
    }

    public List<Visitor> getWaitingVisitors() {
        return new ArrayList<>(waitingLine);
    }

    public void recordServedVisitor(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }

        visitHistory.add(visitor);
        System.out.println("Recorded " + visitor.getName()
                + " in the visit history of " + name + ".");
    }

    public boolean hasServed(Visitor visitor) {
        if (visitor == null) {
            throw new IllegalArgumentException("Visitor must not be null.");
        }

        boolean found = visitHistory.contains(visitor);
        System.out.println("History check at " + name + ": " + visitor.getName()
                + (found ? " is present." : " is not present."));
        return found;
    }

    public int getHistoryCount() {
        return visitHistory.size();
    }

    public List<Visitor> getVisitHistory() {
        return new ArrayList<>(visitHistory);
    }

    public void displayVisitHistory() {
        System.out.println("Visit history at " + name + " in service order:");
        printHistory(visitHistory);
    }

    public void displayVisitHistoryByAge() {
        List<Visitor> ordered = new ArrayList<>(visitHistory);
        Collections.sort(ordered);
        System.out.println("Visit history at " + name + " ordered by age:");
        printHistory(ordered);
    }

    public void displayVisitHistoryByNameAndTicket() {
        List<Visitor> ordered = new ArrayList<>(visitHistory);
        Collections.sort(ordered, new VisitorNameTicketComparator());
        System.out.println("Visit history at " + name + " ordered by name, then ticket type:");
        printHistory(ordered);
    }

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

    protected abstract String getCannotRunReason();

    void restoreOperator(Staff operator) {
        this.operator = operator;
    }

    void restoreWaitingVisitor(Visitor visitor) {
        waitingLine.offer(visitor);
    }

    void restoreHistoryVisitor(Visitor visitor) {
        visitHistory.add(visitor);
    }

    void restoreCycleCount(int cycleCount) {
        if (cycleCount < 0) {
            throw new IllegalArgumentException("Cycle count must not be negative.");
        }
        this.cycleCount = cycleCount;
    }

    @Override
    public String toString() {
        String operatorName = operator == null ? "none" : operator.getName();
        return getClass().getSimpleName() + "[ID=" + id
                + ", Name=" + name
                + ", Batch=" + batchSize
                + ", Price=" + ticketPrice
                + ", MinAge=" + minimumAge
                + ", MaxAge=" + maximumAge
                + ", Operator=" + operatorName
                + ", Waiting=" + waitingLine.size()
                + ", History=" + visitHistory.size()
                + ", Cycles=" + cycleCount + "]";
    }
}