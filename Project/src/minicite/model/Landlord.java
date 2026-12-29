package minicite.model;

public class Landlord extends Person {

    private String miniciteName;
    private Caretaker caretaker;

    public Landlord(String name, String phoneNumber, String miniciteName) {
        super(name, phoneNumber);
        this.miniciteName = miniciteName;
    }

    public String getMiniciteName() {
        return miniciteName;
    }

    public Caretaker getCaretaker() {
        return caretaker;
    }

    public void setCaretaker(Caretaker caretaker) {
        this.caretaker = caretaker;
    }

    @Override
    public String getRole() {
        return "Landlord";
    }

    @Override
    public String toString() {
        return super.toString() + ", Owns: " + miniciteName;
    }
}