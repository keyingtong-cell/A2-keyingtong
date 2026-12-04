import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and restores a park using one comma-separated text file.
 */
public class ParkIO {
    private static final String ATTRACTION_RECORD = "ATTRACTION";
    private static final String OPERATOR_RECORD = "OPERATOR";
    private static final String QUEUE_RECORD = "QUEUE";
    private static final String HISTORY_RECORD = "HISTORY";

    private ParkIO() {
    }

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

    private static List<String> buildSaveLines(Park park) {
        List<Attraction> attractions = park.getAttractions();
        List<String> lines = new ArrayList<>();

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
                    + attraction.getTicketPrice() + ","
                    + attraction.getMinimumAge() + ","
                    + attraction.getMaximumAge() + ","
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

        for (Attraction attraction : attractions) {
            for (Visitor visitor : attraction.getWaitingVisitors()) {
                lines.add(visitorRecord(QUEUE_RECORD, attraction.getId(), visitor));
            }
        }

        for (Attraction attraction : attractions) {
            for (Visitor visitor : attraction.getVisitHistory()) {
                lines.add(visitorRecord(HISTORY_RECORD, attraction.getId(), visitor));
            }
        }

        return lines;
    }

    private static String visitorRecord(String tag, String attractionId, Visitor visitor) {
        return tag + "," + safe(attractionId, "attraction ID") + ","
                + safe(visitor.getId(), "visitor ID") + ","
                + safe(visitor.getName(), "visitor name") + ","
                + visitor.getAge() + ","
                + safe(visitor.getTicketType(), "ticket type");
    }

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

    public static Park load(File file) {
        if (file == null) {
            throw new IllegalArgumentException("File must not be null.");
        }
        if (!file.exists()) {
            System.out.println("Could not restore: file does not exist: "
                    + file.getAbsolutePath());
            return new Park();
        }
        if (!file.isFile() || !file.canRead()) {
            System.out.println("Could not restore: file is not readable: "
                    + file.getAbsolutePath());
            return new Park();
        }

        Park restored = new Park();
        int lineNumber = 0;
        int badLines = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    processLine(restored, line);
                } catch (RuntimeException e) {
                    badLines++;
                    System.out.println("Skipped line " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file.getAbsolutePath()
                    + ": " + e.getMessage());
            return new Park();
        }

        System.out.println("Restored " + restored.getAttractionCount()
                + " attraction(s) from " + file.getAbsolutePath()
                + "; skipped " + badLines + " bad line(s).");
        return restored;
    }

    private static void processLine(Park park, String line) {
        String[] fields = line.split(",", -1);
        String tag = fields[0].trim();

        if (ATTRACTION_RECORD.equals(tag)) {
            requireFieldCount(fields, 9, tag);
            String type = fields[1].trim();
            String id = fields[2].trim();
            String name = fields[3].trim();
            int batchSize = Integer.parseInt(fields[4].trim());
            int ticketPrice = Integer.parseInt(fields[5].trim());
            int minimumAge = Integer.parseInt(fields[6].trim());
            int maximumAge = Integer.parseInt(fields[7].trim());
            int cycleCount = Integer.parseInt(fields[8].trim());

            Attraction attraction;
            if ("RIDE".equals(type)) {
                attraction = new Ride(id, name, batchSize,
                        ticketPrice, minimumAge, maximumAge);
            } else if ("SHOW".equals(type)) {
                attraction = new Show(id, name, batchSize,
                        ticketPrice, minimumAge, maximumAge);
            } else {
                throw new IllegalArgumentException("Unknown attraction type: " + type);
            }

            attraction.restoreCycleCount(cycleCount);
            if (!park.registerAttraction(attraction)) {
                throw new IllegalArgumentException("Duplicate attraction ID: " + id);
            }
            return;
        }

        if (OPERATOR_RECORD.equals(tag)) {
            requireFieldCount(fields, 6, tag);
            Attraction attraction = requireAttraction(park, fields[1]);

            Staff operator = new Staff(fields[2].trim(), fields[3].trim(),
                    Integer.parseInt(fields[4].trim()), fields[5].trim());
            attraction.restoreOperator(operator);
            return;
        }

        if (QUEUE_RECORD.equals(tag)) {
            requireFieldCount(fields, 6, tag);
            Attraction attraction = requireAttraction(park, fields[1]);

            Visitor visitor = new Visitor(fields[2].trim(), fields[3].trim(),
                    Integer.parseInt(fields[4].trim()), fields[5].trim());
            attraction.restoreWaitingVisitor(visitor);
            return;
        }

        if (HISTORY_RECORD.equals(tag)) {
            requireFieldCount(fields, 6, tag);
            Attraction attraction = requireAttraction(park, fields[1]);

            Visitor visitor = new Visitor(fields[2].trim(), fields[3].trim(),
                    Integer.parseInt(fields[4].trim()), fields[5].trim());
            attraction.restoreHistoryVisitor(visitor);
            return;
        }

        throw new IllegalArgumentException("Unknown record type: " + tag);
    }

    private static void requireFieldCount(String[] fields, int expected, String tag) {
        if (fields.length != expected) {
            throw new IllegalArgumentException(tag + " record needs " + expected
                    + " fields but has " + fields.length);
        }
    }

    private static Attraction requireAttraction(Park park, String attractionIdField) {
        String attractionId = attractionIdField.trim();
        Attraction attraction = park.getAttractionById(attractionId);
        if (attraction == null) {
            throw new IllegalArgumentException("Unknown attraction ID: " + attractionId);
        }
        return attraction;
    }
}