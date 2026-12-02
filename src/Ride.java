/**
 * A ride in the park.
 *
 * <p>A ride is a concrete attraction. It currently inherits all shared state
 * and operator management from {@link Attraction}; its own running rules and
 * inspection behaviour will be added in later parts.</p>
 */
public class Ride extends Attraction {
    /**
     * Creates a ride with the supplied identity and batch size.
     *
     * @param id the unique ride identifier
     * @param name the ride name
     * @param batchSize the maximum number of riders served per cycle
     */
    public Ride(String id, String name, int batchSize) {
        super(id, name, batchSize);
    }
}