/**
 * A ride in the park.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean closedForInspection;
    private String lastInspectionResult;

    public Ride(String id, String name, int batchSize) {
        super(id, name, batchSize);
        this.closedForInspection = false;
        this.lastInspectionResult = "No inspection recorded";
    }

    public Ride(String id, String name, int batchSize,
            int ticketPrice, int minimumAge) {
        super(id, name, batchSize, ticketPrice, minimumAge);
        this.closedForInspection = false;
        this.lastInspectionResult = "No inspection recorded";
    }

    public Ride(String id, String name, int batchSize,
            int ticketPrice, int minimumAge, int maximumAge) {
        super(id, name, batchSize, ticketPrice, minimumAge, maximumAge);
        this.closedForInspection = false;
        this.lastInspectionResult = "No inspection recorded";
    }

    @Override
    protected String getCannotRunReason() {
        if (closedForInspection) {
            return "it is closed for inspection";
        }
        if (getWaitingCount() == 0) {
            return "no visitors are waiting";
        }
        return null;
    }

    @Override
    public void startInspection() {
        if (closedForInspection) {
            throw new IllegalStateException("The ride is already closed for inspection.");
        }

        closedForInspection = true;
        System.out.println("Ride " + getName() + " is now CLOSED for inspection.");
    }

    @Override
    public void recordInspectionResult(String result) {
        if (!closedForInspection) {
            throw new IllegalStateException("The ride is not being inspected.");
        }
        if (result == null || result.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspection result must not be null or blank.");
        }

        lastInspectionResult = result.trim();
        System.out.println("Inspection result recorded for ride " + getName()
                + ": " + lastInspectionResult);
    }

    @Override
    public void finishInspection() {
        if (!closedForInspection) {
            throw new IllegalStateException("The ride is not closed for inspection.");
        }

        closedForInspection = false;
        System.out.println("Ride " + getName() + " is now OPEN again.");
    }

    @Override
    public String getInspectionStatus() {
        String state = closedForInspection ? "CLOSED for inspection" : "open";
        return "Ride " + getName() + " is " + state
                + " (last result: " + lastInspectionResult + ")";
    }
}