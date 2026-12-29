package minicite.model;

public abstract class Person {

    private String name;
    private String phoneNumber;

    public Person(String name, String phoneNumber) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // every kind of person must say what role they have
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + phoneNumber + ")";
    }
}