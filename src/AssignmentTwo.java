import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demonstrates the park system for Parts 1 through 8.
 */
public class AssignmentTwo {
    /**
     * Prevents this demonstration-only class from being instantiated.
     */
    private AssignmentTwo() {
    }

    /**
     * Demonstrates all eight parts of the theme park system.
     *
     * <p>The console output is the only display for this demonstration, so each
     * part prints its own heading, actions, and results.</p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("PART 1 - MODELLING THE PARK'S PEOPLE");
        System.out.println("============================================================");

        Staff staffWithPosition = new Staff("2001", "Mia Chen", 34, "Ride Operator");
        Staff staffWithDefaultPosition = new Staff("2002", "Noah Patel", 22);

        System.out.println();
        System.out.println("Staff details:");
        System.out.println(staffWithPosition);
        System.out.println(staffWithDefaultPosition);

        Visitor first = new Visitor("1001", "Ava Brooks", 12, "Child Day Pass");
        Visitor second = new Visitor("1002", "Liam Reed", 35, "Adult Day Pass");
        Visitor third = new Visitor("1003", "Sofia Kim", 19, "Student Pass");
        Visitor fourth = new Visitor("1004", "Ethan Cole", 12, "Child Day Pass");

        System.out.println();
        System.out.println("Visitor details:");
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
        System.out.println(fourth);

        System.out.println();
        System.out.println("Equality is based on type and ID:");
        Visitor samePerson = new Visitor("1001", "Ava B.", 12, "Child Day Pass");
        Visitor differentPerson = new Visitor("1005", "Ava Brooks", 12, "Child Day Pass");
        System.out.println("first.equals(samePerson): " + first.equals(samePerson));
        System.out.println("hashCode equal: " + (first.hashCode() == samePerson.hashCode()));
        System.out.println("first.equals(differentPerson): " + first.equals(differentPerson));

        List<Visitor> visitors = new ArrayList<>();
        visitors.add(second);
        visitors.add(first);
        visitors.add(fourth);
        visitors.add(third);

        System.out.println();
        System.out.println("Visitors before sorting:");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        Collections.sort(visitors);

        System.out.println();
        System.out.println("Visitors after sorting by age (ID breaks ties):");
        for (Visitor visitor : visitors) {
            System.out.println("  " + visitor);
        }

        System.out.println();
        try {
            Visitor invalid = new Visitor("A100", "Invalid ID", 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid visitor rejected: " + e.getMessage());
        }

        // Part 2 - attractions, operators, and inspection.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 2 - MODELLING THE PARK'S ATTRACTIONS");
        System.out.println("============================================================");

        Ride ride = new Ride("R1", "Thunder Run", 4);
        Show show = new Show("S1", "Starlight Live", 40);
        Toilet toilet = new Toilet("T1", "North Plaza Restroom");
        Staff operator = new Staff("2101", "Jordan Lee", 29, "Ride Operator");
        Staff inspector = new Staff("2102", "Priya Shah", 41, "Safety Inspector");

        ride.assignOperator(operator);
        show.assignOperator(operator);

        System.out.println();
        System.out.println("Attraction details:");
        System.out.println(ride);
        System.out.println(show);
        System.out.println(toilet);

        show.removeOperator();

        System.out.println();
        System.out.println("Show after removing its operator:");
        System.out.println(show);

        System.out.println();
        System.out.println("Inspecting the ride and the toilet:");
        inspector.performInspection(ride, "Passed: restraints, brakes and track checked.");
        inspector.performInspection(toilet, "Passed: clean and fully stocked.");

        System.out.println();
        System.out.println("Final inspection status:");
        System.out.println(ride.getInspectionStatus());
        System.out.println(toilet.getInspectionStatus());

        // Part 3 - FIFO waiting line.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 3 - THE WAITING LINE");
        System.out.println("============================================================");

        Ride queueDemo = new Ride("R3", "Sky Swing", 2);
        Visitor q1 = new Visitor("1301", "Ava Brooks", 12, "Child Day Pass");
        Visitor q2 = new Visitor("1302", "Liam Reed", 35, "Adult Day Pass");
        Visitor q3 = new Visitor("1303", "Sofia Kim", 19, "Student Pass");
        Visitor q4 = new Visitor("1304", "Mia Chen", 12, "Child Day Pass");

        queueDemo.joinWaitingLine(q1);
        queueDemo.joinWaitingLine(q2);
        queueDemo.joinWaitingLine(q3);
        queueDemo.joinWaitingLine(q4);

        System.out.println();
        queueDemo.displayWaitingLine();

        Visitor next = queueDemo.removeNextVisitor();
        System.out.println("Next visitor: " + next.getName());

        System.out.println();
        queueDemo.displayWaitingLine();

        // Part 4 - visit history and sorted views.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 4 - THE VISIT HISTORY");
        System.out.println("============================================================");

        Show historyDemo = new Show("S4", "History Hall", 40);
        Visitor h1 = new Visitor("1401", "Ava Brooks", 12, "Child Day Pass");
        Visitor h2 = new Visitor("1402", "Liam Reed", 35, "Adult Day Pass");
        Visitor h3 = new Visitor("1403", "Ava Brooks", 19, "Student Pass");
        Visitor h4 = new Visitor("1404", "Mia Chen", 12, "Child Day Pass");

        historyDemo.recordServedVisitor(h1);
        historyDemo.recordServedVisitor(h2);
        historyDemo.recordServedVisitor(h3);
        historyDemo.recordServedVisitor(h4);
        historyDemo.recordServedVisitor(h1); // Duplicate record: history allows repeats.

        System.out.println();
        historyDemo.displayVisitHistory();

        Visitor probe = new Visitor("1402", "Liam Reed", 35, "Adult Day Pass");
        boolean present = historyDemo.hasServed(probe);
        System.out.println("Lookup result returned to the caller: " + present);

        System.out.println("History size: " + historyDemo.getHistoryCount());

        System.out.println();
        historyDemo.displayVisitHistoryByAge();

        System.out.println();
        historyDemo.displayVisitHistoryByNameAndTicket();

        // Part 5 - running cycles.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 5 - RUNNING CYCLES");
        System.out.println("============================================================");

        Ride ride5 = new Ride("R5", "Comet Coaster", 2);
        Staff rideOperator = new Staff("2501", "Jordan Lee", 29, "Ride Operator");
        ride5.assignOperator(rideOperator);

        Visitor r1 = new Visitor("1501", "Ava Brooks", 12, "Child Day Pass");
        Visitor r2 = new Visitor("1502", "Liam Reed", 35, "Adult Day Pass");
        Visitor r3 = new Visitor("1503", "Sofia Kim", 19, "Student Pass");
        Visitor r4 = new Visitor("1504", "Mia Chen", 12, "Child Day Pass");

        ride5.joinWaitingLine(r1);
        ride5.joinWaitingLine(r2);
        ride5.joinWaitingLine(r3);
        ride5.joinWaitingLine(r4);

        System.out.println();
        System.out.println("Ride before its first cycle:");
        System.out.println(ride5);

        int firstRideCycle = ride5.runCycle();
        System.out.println("First ride cycle served " + firstRideCycle + " visitor(s).");

        System.out.println();
        ride5.displayWaitingLine();
        ride5.displayVisitHistory();

        int secondRideCycle = ride5.runCycle();
        System.out.println("Second ride cycle served " + secondRideCycle + " visitor(s).");

        int thirdRideCycle = ride5.runCycle();
        System.out.println("Third ride cycle served " + thirdRideCycle + " visitor(s).");

        Visitor r5 = new Visitor("1505", "Noah Patel", 22, "Adult Day Pass");
        ride5.joinWaitingLine(r5);
        ride5.removeOperator();

        int noOperatorCycle = ride5.runCycle();
        System.out.println("Ride without an operator served " + noOperatorCycle + " visitor(s).");

        ride5.assignOperator(rideOperator);
        ride5.startInspection();

        int closedCycle = ride5.runCycle();
        System.out.println("Ride while closed served " + closedCycle + " visitor(s).");

        ride5.finishInspection();

        int reopenedCycle = ride5.runCycle();
        System.out.println("Ride after reopening served " + reopenedCycle + " visitor(s).");

        System.out.println();
        System.out.println("Ride final state:");
        System.out.println(ride5);
        ride5.displayVisitHistory();

        Show show5 = new Show("S5", "Moonlight Parade", 3);
        Staff showOperator = new Staff("2502", "Priya Shah", 41, "Show Operator");
        show5.assignOperator(showOperator);

        Visitor s1 = new Visitor("1511", "Ava Brooks", 12, "Child Day Pass");
        Visitor s2 = new Visitor("1512", "Liam Reed", 35, "Adult Day Pass");
        Visitor s3 = new Visitor("1513", "Sofia Kim", 19, "Student Pass");

        show5.joinWaitingLine(s1);
        show5.joinWaitingLine(s2);
        show5.joinWaitingLine(s3);

        int firstShowCycle = show5.runCycle();
        System.out.println("First show cycle served " + firstShowCycle + " visitor(s).");

        System.out.println();
        System.out.println("Show after its first performance:");
        System.out.println(show5);

        int emptyShowCycle = show5.runCycle();
        System.out.println("Empty show cycle served " + emptyShowCycle + " visitor(s).");

        System.out.println();
        System.out.println("Show after the empty performance:");
        System.out.println(show5);
        show5.displayVisitHistory();

        // Part 6 - managing the park.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 6 - MANAGING THE PARK");
        System.out.println("============================================================");

        Park park = new Park();
        Ride riverside = new Ride("R6", "Riverside Rapids", 3);
        Show sunset = new Show("S6", "Sunset Show", 50);
        Show theatre = new Show("S6B", "Puppet Theatre", 25);

        park.registerAttraction(riverside);
        park.registerAttraction(sunset);
        park.registerAttraction(theatre);
        park.registerAttraction(new Show("R6", "Duplicate ID", 10)); // Must be rejected.

        Visitor ava = new Visitor("1601", "Ava Brooks", 12, "Child Day Pass");
        Visitor sameAva = new Visitor("1601", "Ava Brooks", 12, "Child Day Pass");
        Visitor liam = new Visitor("1602", "Liam Reed", 35, "Adult Day Pass");
        Visitor sofia = new Visitor("1603", "Sofia Kim", 19, "Student Pass");

        riverside.recordServedVisitor(ava);
        sunset.recordServedVisitor(sameAva);
        sunset.recordServedVisitor(ava);
        theatre.recordServedVisitor(liam);
        theatre.recordServedVisitor(sofia);

        System.out.println();
        Attraction found = park.findAttraction("S6");
        if (found != null) {
            System.out.println("Found: " + found.getName()
                    + " (" + found.getClass().getSimpleName() + ")");
        }

        System.out.println();
        park.printSeatReport();

        System.out.println();
        park.printDistinctVisitorReport();

        // Part 7 - backup and restore.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 7 - BACKUP AND RESTORE");
        System.out.println("============================================================");

        Ride backupRide = new Ride("R7", "Thunder Run", 2);
        Show backupShow = new Show("S7", "Starlight Live", 10);
        Staff backupRideOperator = new Staff("2701", "Jordan Lee", 29, "Ride Operator");
        Staff backupShowOperator = new Staff("2702", "Priya Shah", 41, "Show Operator");

        backupRide.assignOperator(backupRideOperator);
        backupShow.assignOperator(backupShowOperator);

        Visitor br1 = new Visitor("1701", "Ava Brooks", 12, "Child Day Pass");
        Visitor br2 = new Visitor("1702", "Liam Reed", 35, "Adult Day Pass");
        Visitor br3 = new Visitor("1703", "Sofia Kim", 19, "Student Pass");
        Visitor br4 = new Visitor("1704", "Mia Chen", 12, "Child Day Pass");
        Visitor bs1 = new Visitor("1711", "Ethan Cole", 12, "Child Day Pass");
        Visitor bs2 = new Visitor("1712", "Noah Patel", 22, "Adult Day Pass");

        backupRide.joinWaitingLine(br1);
        backupRide.joinWaitingLine(br2);
        backupRide.joinWaitingLine(br3);
        backupRide.joinWaitingLine(br4);
        backupShow.joinWaitingLine(bs1);
        backupShow.joinWaitingLine(bs2);

        backupRide.runCycle();
        backupShow.runCycle();

        Park original = new Park();
        original.registerAttraction(backupRide);
        original.registerAttraction(backupShow);

        System.out.println();
        System.out.println("Original park before saving:");
        original.printState();

        File backup = new File("park-backup.txt");
        if (!ParkIO.save(original, backup)) {
            System.out.println("Restore skipped because the save failed.");
            return;
        }

        Park restored = ParkIO.load(backup);
        System.out.println();
        System.out.println("Restored park:");
        restored.printState();

        System.out.println();
        System.out.println("Restored state matches original: "
                + original.hasSameStateAs(restored));

        System.out.println();
        System.out.println("Attempting to load a missing file:");
        Park empty = ParkIO.load(new File("park-missing.txt"));
        System.out.println("Attractions in the missing-file result: "
                + empty.getAttractionCount());

        File corrupt = new File("park-corrupt.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(corrupt))) {
            writer.write("ATTRACTION,RIDE,R99,Test Ride,3,0");
            writer.newLine();
            writer.write("QUEUE,R99,1991,Valid Visitor,20,Day Pass");
            writer.newLine();
            writer.write("ATTRACTION,SHOW,S99,Incomplete Record");
            writer.newLine();
            writer.write("QUEUE,R99,1992,Bad Age,not-a-number,Day Pass");
            writer.newLine();
            writer.write("ALIEN,unexpected,record");
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not create the corrupt demo file: " + e.getMessage());
            return;
        }

        System.out.println();
        System.out.println("Attempting to load a corrupted file:");
        Park partial = ParkIO.load(corrupt);
        System.out.println("Attractions recovered from the corrupt file: "
                + partial.getAttractionCount());
        partial.printState();

        // Part 8 - concurrent operation.
        System.out.println();
        System.out.println("============================================================");
        System.out.println("PART 8 - RUNNING THE PARK CONCURRENTLY");
        System.out.println("============================================================");

        Park concurrentPark = new Park();
        Ride concurrentRide = new Ride("R8", "Comet Coaster", 2);
        Show concurrentShow = new Show("S8", "Moonlight Show", 3);
        Staff concurrentRideOperator = new Staff(
                "2801", "Jordan Lee", 29, "Ride Operator");
        Staff concurrentShowOperator = new Staff(
                "2802", "Priya Shah", 41, "Show Operator");

        concurrentRide.assignOperator(concurrentRideOperator);
        concurrentShow.assignOperator(concurrentShowOperator);
        concurrentPark.registerAttraction(concurrentRide);
        concurrentPark.registerAttraction(concurrentShow);

        for (int i = 1; i <= 6; i++) {
            concurrentRide.joinWaitingLine(
                    new Visitor("18" + i, "Rider " + i, 18 + i, "Day Pass"));
        }
        for (int i = 1; i <= 4; i++) {
            concurrentShow.joinWaitingLine(
                    new Visitor("19" + i, "Audience " + i, 18 + i, "Day Pass"));
        }

        System.out.println();
        System.out.println("Starting two attraction tasks on a fixed thread pool of size 2.");
        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.execute(new AttractionTask(concurrentPark, concurrentRide, 3, 40));
        pool.execute(new AttractionTask(concurrentPark, concurrentShow, 3, 40));
        pool.shutdown();

        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println();
        System.out.println("Ride seats served: " + concurrentRide.getHistoryCount());
        System.out.println("Show seats served: " + concurrentShow.getHistoryCount());

        int expectedTotal = concurrentRide.getHistoryCount()
                + concurrentShow.getHistoryCount();
        int reportedTotal = concurrentPark.getTotalServedSeats();

        System.out.println("Expected park total: " + expectedTotal);
        System.out.println("Reported park total: " + reportedTotal);
        System.out.println("Shared total correct: " + (expectedTotal == reportedTotal));
    }
}