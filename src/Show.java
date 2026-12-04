/**
 * A show in the park.
 */
public class Show extends Attraction {
    public Show(String id, String name, int batchSize) {
        super(id, name, batchSize);
    }

    public Show(String id, String name, int batchSize,
            int ticketPrice, int minimumAge) {
        super(id, name, batchSize, ticketPrice, minimumAge);
    }

    public Show(String id, String name, int batchSize,
            int ticketPrice, int minimumAge, int maximumAge) {
        super(id, name, batchSize, ticketPrice, minimumAge, maximumAge);
    }

    @Override
    protected String getCannotRunReason() {
        return null;
    }
}