package session15.gioi2;

import java.util.LinkedList;
import java.util.Queue;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority; // 1: cấp cứu, 2: thường

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Patient[ID=" + id + ", Name=" + name + ", Priority=" + (priority == 1 ? "Cấp cứu" : "Thường") + "]";
    }
}

class EmergencyQueue {
    private Queue<EmergencyPatient> emergencyQueue;
    private Queue<EmergencyPatient> normalQueue;

    public EmergencyQueue() {
        emergencyQueue = new LinkedList<>();
        normalQueue = new LinkedList<>();
    }

    public void addPatient(EmergencyPatient p) {
        if (p.getPriority() == 1) {
            emergencyQueue.add(p);
        } else {
            normalQueue.add(p);
        }
    }

    public EmergencyPatient callNextPatient() {
        if (!emergencyQueue.isEmpty()) {
            return emergencyQueue.poll();
        } else if (!normalQueue.isEmpty()) {
            return normalQueue.poll();
        }
        return null; // No patients in the queue
    }

    public void displayQueue() {
        System.out.println("Emergency Queue:");
        for (EmergencyPatient p : emergencyQueue) {
            System.out.println(p);
        }
        System.out.println("Normal Queue:");
        for (EmergencyPatient p : normalQueue) {
            System.out.println(p);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        EmergencyQueue queue = new EmergencyQueue();
        queue.addPatient(new EmergencyPatient("P001", "John Doe", 1));
        queue.addPatient(new EmergencyPatient("P002", "Jane Smith", 2));
        queue.addPatient(new EmergencyPatient("P003", "Alice Brown", 1));
        queue.addPatient(new EmergencyPatient("P004", "Bob White", 2));
        System.out.println("Initial Queue:");
        queue.displayQueue();
        System.out.println("\nCalling Patients:");
        EmergencyPatient nextPatient;
        while ((nextPatient = queue.callNextPatient()) != null) {
            System.out.println("Next Patient: " + nextPatient);
        }
        System.out.println("\nQueue after all patients are called:");
        queue.displayQueue();
    }
}
