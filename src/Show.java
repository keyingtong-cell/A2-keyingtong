/**
 * A show in the park.
 *
 * <p>A show is a concrete attraction. It currently inherits all shared state
 * and operator management from {@link Attraction}; its own running rules will
 * be added in a later part.</p>
 */
public class Show extends Attraction {
    /**
     * Creates a show with the supplied identity and batch size.
     *
     * @param id the unique show identifier
     * @param name the show name
     * @param batchSize the maximum audience size per performance
     */
    public Show(String id, String name, int batchSize) {
        super(id, name, batchSize);
    }
}

