import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves a park to one comma-separated text file.
 *
 * <p>Records are grouped in dependency order: attractions first, then their
 * operators, waiting visitors, and visit history. Every string field is checked
 * before writing so the file can be read back by the same simple format.</p>
 */
public class ParkIO {
    private static final String ATTRACTION_RECORD = "ATTRACTION";
    private static final String OPERATOR_RECORD = "OPERATOR";
    private static final String QUEUE_RECORD = "QUEUE";
    private static final String HISTORY_RECORD = "HISTORY";

    /**
     * Prevents this utility class from being instantiated.
     */
    private ParkIO() {
    }

    /**
     * Saves a park to one text file.
     *
     * <p>All records are built and validated before the output file is opened.
     * If a field contains the delimiter, the save fails without writing a
     * partial backup.</p>
     *
     * @param park the park to save
     * @param file the destination file
     * @return true when the file was written successfully
     * @throws IllegalArgumentException if park or file is null
     */
    public static boolean save(Park park, File file) {
        if (park == null || file == null) {
            throw new IllegalArgumentException("Park and file must not be null.");
        }

        List<String> lines;
        try {
            lines = buildSaveLines(park);
        } catch (IllegalArgumentException e) {
            System.out.println("Save failed: " + e.getMessage());
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }

            System.out.println("Saved " + park.getAttractionCount()
                    + " attraction(s) in " + lines.size()
                    + " record(s) to " + file.getAbsolutePath() + ".");
            return true;
        } catch (IOException e) {
            System.out.println("Save failed for " + file.getAbsolutePath()
                    + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Builds every output line before the file is opened.
     *
     * <p>The three passes preserve dependencies: attractions and operators are
     * written first, then queues, then history records.</p>
     *
     * @param park the park to describe
     * @return the complete list of records
     * @throws IllegalArgumentException if a string field contains a delimiter
     */
    private static List<String> buildSaveLines(Park park) {
        List<Attraction> attractions = park.getAttractions();
        List<String> lines = new ArrayList<>();

        // First pass: attractions and their operators.
        for (Attraction attraction : attractions) {
            String type;
            if (attraction instanceof Ride) {
                type = "RIDE";
            } else if (attraction instanceof Show) {
                type = "SHOW";
            } else {
                throw new IllegalArgumentException("Unsupported attraction type: "
                        + attraction.getClass().getSimpleName());
            }

            lines.add(ATTRACTION_RECORD + "," + type + ","
                    + safe(attraction.getId(), "attraction ID") + ","
                    + safe(attraction.getName(), "attraction name") + ","
                    + attraction.getBatchSize() + ","
                    + attraction.getCycleCount());

            Staff operator = attraction.getOperator();
            if (operator != null) {
                lines.add(OPERATOR_RECORD + ","
                        + safe(attraction.getId(), "attraction ID") + ","
                        + safe(operator.getId(), "operator ID") + ","
                        + safe(operator.getName(), "operator name") + ","
                        + operator.getAge() + ","
                        + safe(operator.getPosition(), "operator position"));
            }
        }

        // Second pass: waiting visitors.
        for (Attraction attraction : attractions) {
            for (Visitor visitor : attraction.getWaitingVisitors()) {
                lines.add(visitorRecord(QUEUE_RECORD, attraction.getId(), visitor));
            }
        }

        // Third pass: visit history.
        for (Attraction attraction : attractions) {
            for (Visitor visitor : attraction.getVisitHistory()) {
                lines.add(visitorRecord(HISTORY_RECORD, attraction.getId(), visitor));
            }
        }

        return lines;
    }

    /**
     * Formats one queue or history record.
     *
     * @param tag the record type
     * @param attractionId the owning attraction ID
     * @param visitor the visitor to write
     * @return the formatted record
     */
    private static String visitorRecord(String tag, String attractionId, Visitor visitor) {
        return tag + "," + safe(attractionId, "attraction ID") + ","
                + safe(visitor.getId(), "visitor ID") + ","
                + safe(visitor.getName(), "visitor name") + ","
                + visitor.getAge() + ","
                + safe(visitor.getTicketType(), "ticket type");
    }

    /**
     * Rejects a string that contains this file format's delimiters.
     *
     * @param value the value to check
     * @param fieldName the field name used in the error message
     * @return the original value
     * @throws IllegalArgumentException if the value is null or contains a comma
     *         or line break
     */
    private static String safe(String value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null.");
        }
        if (value.indexOf(',') >= 0
                || value.indexOf('\n') >= 0
                || value.indexOf('\r') >= 0) {
            throw new IllegalArgumentException(fieldName
                    + " must not contain a comma or line break: " + value);
        }
        return value;
    }
}