/**
 * A show in the park.
 *
 * <p>A show needs an operator, but unlike a ride it may run with an empty
 * audience. An empty performance is valid and still counts as a cycle.</p>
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

    /**
     * Returns null because a show has no refusal rule beyond the operator check
     * performed by {@link Attraction#runCycle()}. An empty house is allowed.
     *
     * @return null, because a show may always run once an operator is assigned
     */
    @Override
    protected String getCannotRunReason() {
        return null;
    }
}