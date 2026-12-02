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
     * Returns the common details in a readable form.
     *
     * @return the person's ID, name, and age
     */
    @Override
    public String toString() {
        return "ID=" + id + ", Name=" + name + ", Age=" + age;
    }
}