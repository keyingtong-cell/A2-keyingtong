import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates the Person, Staff, and Visitor classes for Part 1.
 */
public class AssignmentTwo {
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("PART 1 - MODELLING THE PARK'S PEOPLE");
        System.out.println("============================================================");

        // Two staff members: one with a position, one using the default.
        Staff staffWithPosition = new Staff("2001", "Mia Chen", 34, "Ride Operator");
        Staff staffWithDefaultPosition = new Staff("2002", "Noah Patel", 22);

        System.out.println();
        System.out.println("Staff details:");
        System.out.println(staffWithPosition);
        System.out.println(staffWithDefaultPosition);

        // Four visitors, including two who are both 12 years old.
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

        // Equality depends on the concrete type and the ID, not the name.
        System.out.println();
        System.out.println("Equality is based on type and ID:");
        Visitor samePerson = new Visitor("1001", "Ava B.", 12, "Child Day Pass");
        Visitor differentPerson = new Visitor("1005", "Ava Brooks", 12, "Child Day Pass");

        System.out.println("first.equals(samePerson): " + first.equals(samePerson));
        System.out.println("hashCode equal: " + (first.hashCode() == samePerson.hashCode()));
        System.out.println("first.equals(differentPerson): " + first.equals(differentPerson));

        // Add the visitors in an intentionally unsorted order.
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

        // An invalid ID is rejected by the Person constructor.
        System.out.println();
        try {
            Visitor invalid = new Visitor("A100", "Invalid ID", 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid visitor rejected: " + e.getMessage());
        }
    }
}