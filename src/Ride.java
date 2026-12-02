/**
 * A ride in the park.
 *
 * <p>A ride is an attraction that can also be inspected. It may only run when
 * an operator is present, at least one visitor is waiting, and it is not closed
 * for inspection.</p>
 */
public class Ride extends Attraction implements Inspectable {
    private boolean closedForInspection;
    private String lastInspectionResult;

    /**
     * Creates a ride with the supplied identity and batch size.
     *
     * @param id the unique ride identifier
     * @param name the ride name
     * @param batchSize the maximum number of riders served per cycle
     */
    public Ride(String id, String name, int batchSize) {
        super(id, name, batchSize);
        this.closedForInspection = false;
        this.lastInspectionResult = "No inspection recorded";
    }

    /**
     * Returns why this ride cannot run, or null when it can.
     *
     * <p>The operator check is handled by {@link Attraction#runCycle()}; this
     * method only supplies the ride-specific rules.</p>
     *
     * @return a refusal reason, or null when the ride may run
     */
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

    /**
     * Closes the ride for an inspection.
     *
     * @throws IllegalStateException if the ride is already closed for inspection
     */
    @Override
    public void startInspection() {
        if (closedForInspection) {
            throw new IllegalStateException("The ride is already closed for inspection.");
        }

        closedForInspection = true;
        System.out.println("Ride " + getName() + " is now CLOSED for inspection.");
    }

    /**
     * Records the result of the inspection that is currently underway.
     *
     * @param result the inspection outcome
     * @throws IllegalStateException if the ride is not being inspected
     * @throws IllegalArgumentException if the result is null or blank
     */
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

    /**
     * Finishes the current inspection and reopens the ride.
     *
     * @throws IllegalStateException if the ride is not closed for inspection
     */
    @Override
    public void finishInspection() {
        if (!closedForInspection) {
            throw new IllegalStateException("The ride is not closed for inspection.");
        }

        closedForInspection = false;
        System.out.println("Ride " + getName() + " is now OPEN again.");
    }

    /**
     * Returns the ride's current inspection state and latest result.
     *
     * @return the inspection status
     */
    @Override
    public String getInspectionStatus() {
        String state = closedForInspection ? "CLOSED for inspection" : "open";
        return "Ride " + getName() + " is " + state
                + " (last result: " + lastInspectionResult + ")";
    }
}