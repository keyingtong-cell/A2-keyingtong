import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates the Person, Staff, Visitor, Attraction, Ride, Show, and Toilet
 * classes for Parts 1 and 2.
 */
public class AssignmentTwo {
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
    }
}