package session15.xuatsac1;

public class Patient {
    private String id;
    private String name;

    public Patient(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Patient[ID=" + id + ", Name=" + name + "]";
    }
}