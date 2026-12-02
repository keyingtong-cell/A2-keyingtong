/**
 * A toilet facility that can be inspected by park staff.
 *
 * <p>A toilet is not an Attraction, but it implements the same Inspectable
 * contract as a ride so staff can inspect either one through the interface.</p>
 */
public class Toilet implements Inspectable {
    private final String id;
    private final String location;
    private boolean closedForInspection;
    private String lastInspectionResult;

    /**
     * Creates a toilet with its identifier and location.
     *
     * @param id the facility identifier
     * @param location the toilet's location in the park
     * @throws IllegalArgumentException if the ID or location is null or blank
     */
    public Toilet(String id, String location) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet ID must not be null or blank.");
        }
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet location must not be null or blank.");
        }

        this.id = id.trim();
        this.location = location.trim();
        this.closedForInspection = false;
        this.lastInspectionResult = "No inspection recorded";
    }

    /**
     * Returns the facility identifier.
     *
     * @return the identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the facility location.
     *
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Starts an inspection and closes the toilet.
     *
     * @throws IllegalStateException if the toilet is already closed for an
     *         inspection
     */
    @Override
    public void startInspection() {
        if (closedForInspection) {
            throw new IllegalStateException("The toilet is already closed for inspection.");
        }

        closedForInspection = true;
        System.out.println("Toilet " + id + " at " + location
                + " is now CLOSED for inspection.");
    }

    /**
     * Records the result of the inspection that is currently underway.
     *
     * @param result the inspection outcome
     * @throws IllegalStateException if the toilet is not being inspected
     * @throws IllegalArgumentException if the result is null or blank
     */
    @Override
    public void recordInspectionResult(String result) {
        if (!closedForInspection) {
            throw new IllegalStateException("The toilet is not being inspected.");
        }
        if (result == null || result.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspection result must not be null or blank.");
        }

        lastInspectionResult = result.trim();
        System.out.println("Inspection result recorded for toilet " + id
                + ": " + lastInspectionResult);
    }

    /**
     * Finishes the current inspection and reopens the toilet.
     *
     * @throws IllegalStateException if the toilet is not closed for inspection
     */
    @Override
    public void finishInspection() {
        if (!closedForInspection) {
            throw new IllegalStateException("The toilet is not closed for inspection.");
        }

        closedForInspection = false;
        System.out.println("Toilet " + id + " at " + location + " is now OPEN again.");
    }

    /**
     * Returns the toilet's current inspection state and latest result.
     *
     * @return the inspection status
     */
    @Override
    public String getInspectionStatus() {
        String state = closedForInspection ? "CLOSED for inspection" : "open";
        return "Toilet " + id + " at " + location + " is " + state
                + " (last result: " + lastInspectionResult + ")";
    }

    /**
     * Returns a one-line summary of the toilet.
     *
     * @return the toilet's ID, location, inspection state, and latest result
     */
    @Override
    public String toString() {
        String state = closedForInspection ? "CLOSED for inspection" : "open";
        return "Toilet[ID=" + id
                + ", Location=" + location
                + ", State=" + state
                + ", LastResult=" + lastInspectionResult + "]";
    }
}