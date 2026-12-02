/**
 * Defines the capability of being inspected.
 *
 * <p>This interface represents an inspection lifecycle: start the inspection,
 * record its result, finish the inspection, and report the current status.
 * It deliberately contains no attraction-specific behaviour such as waiting
 * lines, visit history, or runCycle(), because a toilet must be able to
 * implement this contract without being an Attraction.</p>
 */
public interface Inspectable {
    /**
     * Starts an inspection and marks the object as closed.
     */
    void startInspection();

    /**
     * Records the result of the inspection that is currently underway.
     *
     * @param result the inspection outcome
     */
    void recordInspectionResult(String result);

    /**
     * Finishes the current inspection and marks the object as open again.
     */
    void finishInspection();

    /**
     * Returns the current inspection state and the latest recorded result.
     *
     * @return a human-readable inspection status
     */
    String getInspectionStatus();
}