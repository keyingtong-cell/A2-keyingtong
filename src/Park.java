import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Manages all attractions in the park and reports park-wide visitor statistics.
 *
 * <p>Attractions are indexed by ID in a {@link HashMap}, so lookup is direct
 * instead of scanning a list. Distinct visitors are collected in a
 * {@link HashSet}, so the same person is counted only once even after several
 * visits.</p>
 */
public class Park {
    private final Map<String, Attraction> attractions;
    private int totalServedSeats;

    /**
     * Creates an empty park.
     */
    public Park() {
        this.attractions = new HashMap<>();
        this.totalServedSeats = 0;
    }

    /**
     * Registers an attraction under its unique identifier.
     *
     * @param attraction the attraction to register
     * @return true when the attraction was registered, false when its ID is
     *         already in use
     * @throws IllegalArgumentException if the attraction is null
     */
    public boolean registerAttraction(Attraction attraction) {
        if (attraction == null) {
            throw new IllegalArgumentException("Attraction must not be null.");
        }

        Attraction existing = attractions.get(attraction.getId());
        if (existing != null) {
            System.out.println("Cannot register " + attraction.getName()
                    + ": ID " + attraction.getId()
                    + " is already used by " + existing.getName() + ".");
            return false;
        }

        attractions.put(attraction.getId(), attraction);
        System.out.println("Registered " + attraction.getName()
                + " with ID " + attraction.getId() + ".");
        return true;
    }

    /**
     * Looks up an attraction without printing anything.
     *
     * <p>Package-private so ParkIO can restore records without filling the
     * console with lookup messages.</p>
     *
     * @param id the identifier to look up
     * @return the matching attraction, or null when it is not registered
     */
    Attraction getAttractionById(String id) {
        if (id == null) {
            return null;
        }
        return attractions.get(id.trim());
    }

    /**
     * Finds an attraction by ID and prints the lookup result.
     *
     * <p>This public method is for demonstrations. It delegates the actual
     * lookup to the silent package-private method and only adds logging.</p>
     *
     * @param id the identifier to look up
     * @return the matching attraction, or null when it is not registered
     */
    public Attraction findAttraction(String id) {
        if (id == null) {
            return null;
        }

        Attraction found = getAttractionById(id);
        String lookupId = id.trim();
        if (found == null) {
            System.out.println("Lookup " + lookupId + ": no attraction found.");
        } else {
            System.out.println("Lookup " + lookupId + ": found - "
                    + found.getName() + ".");
        }
        return found;
    }

    /**
     * Returns a snapshot of all registered attractions.
     *
     * @return a new list containing the registered attractions
     */
    public List<Attraction> getAttractions() {
        return new ArrayList<>(attractions.values());
    }

    /**
     * Returns how many attractions are registered.
     *
     * @return the number of attractions
     */
    public int getAttractionCount() {
        return attractions.size();
    }

    /**
     * Prints every registered attraction using its toString() method.
     */
    public void printState() {
        System.out.println("Park state (" + attractions.size() + " attraction(s)):");
        if (attractions.isEmpty()) {
            System.out.println("  [empty park]");
            return;
        }

        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction);
        }
    }

    /**
     * Compares this park with another park for identical saved state.
     *
     * @param other the park to compare with
     * @return true when both parks hold the same state
     */
    public boolean hasSameStateAs(Park other) {
        if (other == null || attractions.size() != other.attractions.size()) {
            return false;
        }

        for (String id : attractions.keySet()) {
            Attraction mine = attractions.get(id);
            Attraction theirs = other.attractions.get(id);
            if (theirs == null) {
                return false;
            }
            if (mine.getClass() != theirs.getClass()) {
                return false;
            }
            if (mine.getBatchSize() != theirs.getBatchSize()
                    || mine.getCycleCount() != theirs.getCycleCount()) {
                return false;
            }

            Staff myOperator = mine.getOperator();
            Staff otherOperator = theirs.getOperator();
            if (myOperator == null) {
                if (otherOperator != null) {
                    return false;
                }
            } else if (!myOperator.equals(otherOperator)) {
                return false;
            }

            if (!mine.getWaitingVisitors().equals(theirs.getWaitingVisitors())) {
                return false;
            }
            if (!mine.getVisitHistory().equals(theirs.getVisitHistory())) {
                return false;
            }
        }

        return true;
    }

    /**
     * Adds seats served by one attraction to the shared park-wide total.
     *
     * <p>This method is synchronized because the read-modify-write operation
     * is not atomic when several worker threads update the same total.</p>
     *
     * @param seats the number of seats served in a cycle
     * @throws IllegalArgumentException if seats is negative
     */
    public synchronized void addServedSeatsToParkTotal(int seats) {
        if (seats < 0) {
            throw new IllegalArgumentException("Served seats must not be negative.");
        }
        // totalServedSeats += seats is a read-modify-write sequence, not atomic; concurrent updates can lose counts, so this method must be synchronized.
        totalServedSeats += seats;
        System.out.println("Park total + " + seats + " -> " + totalServedSeats
                + " [" + Thread.currentThread().getName() + "]");
    }

    /**
     * Returns the current park-wide served-seat total.
     *
     * @return the total seats served
     */
    public synchronized int getTotalServedSeats() {
        return totalServedSeats;
    }

    /**
     * Prints the number of seats served by each attraction.
     */
    public void printSeatReport() {
        System.out.println("Seats served by each attraction:");
        if (attractions.isEmpty()) {
            System.out.println("  [no attractions registered]");
            return;
        }

        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction.getName()
                    + " [" + attraction.getId() + "]: "
                    + attraction.getHistoryCount() + " seat(s).");
        }
    }

    /**
     * Counts the distinct visitors served across the whole park.
     *
     * @return the number of different visitors
     */
    public int countDistinctVisitors() {
        return collectDistinctVisitors().size();
    }

    /**
     * Prints the number of distinct visitors and one line per visitor.
     */
    public void printDistinctVisitorReport() {
        Set<Visitor> distinctVisitors = collectDistinctVisitors();
        System.out.println("Distinct visitors served across the park: "
                + distinctVisitors.size());

        for (Visitor visitor : distinctVisitors) {
            System.out.println("  " + visitor.getName()
                    + " (ID " + visitor.getId() + ")");
        }
    }

    /**
     * Collects every visitor from every attraction history exactly once.
     *
     * @return a set containing each distinct visitor once
     */
    private Set<Visitor> collectDistinctVisitors() {
        Set<Visitor> distinctVisitors = new HashSet<>();
        for (Attraction attraction : attractions.values()) {
            distinctVisitors.addAll(attraction.getVisitHistory());
        }
        return distinctVisitors;
    }
}