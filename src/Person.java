import java.util.Objects;

/**
 * Stores the identity details shared by every person in the park.
 *
 * <p>This class is abstract because the park only creates specific kinds of
 * person; a plain {@code Person} on its own would not represent a complete
 * entity. The constructor is protected so that only subclasses can supply the
 * common details.</p>
 */
public abstract class Person {
    private final String id;
    private final String name;
    private final int age;

    /**
     * Creates a person after validating the common details.
     *
     * @param id the person's numeric identifier
     * @param name the person's name
     * @param age the person's age in years
     * @throws IllegalArgumentException if an argument is invalid
     */
    protected Person(String id, String name, int age) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID must not be null or empty.");
        }

        // Use character-range checks: IDs may contain digits only, so any character outside '0' to '9' (letters and spaces included) is rejected here.
        for (int i = 0; i < id.length(); i++) {
            char character = id.charAt(i);
            if (character < '0' || character > '9') {
                throw new IllegalArgumentException("ID must contain digits only: " + id);
            }
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or blank.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }

        this.id = id;
        this.name = name.trim();
        this.age = age;
    }

    /**
     * Returns the person's identifier.
     *
     * @return the numeric identifier as a String
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the person's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's age.
     *
     * @return the age in years
     */
    public int getAge() {
        return age;
    }

    /**
     * Compares this person with another object for equality.
     *
     * <p>Two objects represent the same person only when they have the same
     * concrete type and the same ID. A staff member and a visitor with the same
     * ID are therefore not equal.</p>
     *
     * @param other the object to compare with
     * @return true when both objects represent the same person
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        // Use getClass(), not instanceof: a Staff and a Visitor with the same ID are different people, so the concrete type must match too.
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return id.equals(person.id);
    }

    /**
     * Returns a hash code that is consistent with {@link #equals(Object)}.
     *
     * <p>The ID alone is used because it is the only field compared by
     * {@code equals}.</p>
     *
     * @return a hash code based on the person's ID
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Returns the common details in a readable form.
     *
     * @return the person's ID, name, and age
     */
    @Override
    public String toString() {
        return "ID=" + id + ", Name=" + name + ", Age=" + age;
    }
}