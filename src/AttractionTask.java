/**
 * Runs a fixed number of cycles for one attraction on a worker thread.
 *
 * <p>Each task only accesses its own attraction, whose queue and history are
 * independent. The shared park total is updated through Park's synchronized
 * method, so concurrent updates do not lose counts.</p>
 */
public class AttractionTask implements Runnable {
    private final Park park;
    private final Attraction attraction;
    private final int cycles;
    private final long pauseMillis;

    /**
     * Creates a task for one attraction.
     *
     * @param park the shared park whose total is updated
     * @param attraction the attraction this task runs
     * @param cycles the number of cycles to run
     * @param pauseMillis the pause after each cycle, in milliseconds
     * @throws IllegalArgumentException if an argument is invalid
     */
    public AttractionTask(Park park, Attraction attraction, int cycles, long pauseMillis) {
        if (park == null) {
            throw new IllegalArgumentException("Park must not be null.");
        }
        if (attraction == null) {
            throw new IllegalArgumentException("Attraction must not be null.");
        }
        if (cycles <= 0) {
            throw new IllegalArgumentException("Cycles must be greater than zero.");
        }
        if (pauseMillis < 0) {
            throw new IllegalArgumentException("Pause must not be negative.");
        }

        this.park = park;
        this.attraction = attraction;
        this.cycles = cycles;
        this.pauseMillis = pauseMillis;
    }

    /**
     * Runs the requested cycles and updates the shared park total after each
     * cycle.
     */
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Starting " + cycles
                + " cycle(s) for " + attraction.getName() + ".");

        for (int cycle = 1; cycle <= cycles; cycle++) {
            System.out.println("[" + threadName + "] Requesting cycle " + cycle
                    + " for " + attraction.getName() + ".");

            int served = attraction.runCycle();
            park.addServedSeatsToParkTotal(served);

            try {
             // Sleep is not business logic; it widens the interleaving window so the console shows real concurrent execution.   
                Thread.sleep(pauseMillis);
            } catch (InterruptedException e) {
                System.out.println("[" + threadName
                        + "] Interrupted, stopping this task.");
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("[" + threadName + "] Finished "
                + attraction.getName() + ".");
    }
}