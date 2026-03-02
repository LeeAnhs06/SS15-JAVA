package session15.kha2;

public class Main {
    public static void main(String[] args) {
        PatientQueue patientQueue = new PatientQueue();
        patientQueue.addPatient(new Patient("P001", "John Doe", 30));
        patientQueue.addPatient(new Patient("P002", "Jane Smith", 25));
        patientQueue.addPatient(new Patient("P003", "Alice Brown", 40));
        System.out.println("Current Queue:");
        patientQueue.displayQueue();
        System.out.println("\nCalling next patient:");
        System.out.println(patientQueue.callNextPatient());
        System.out.println("\nQueue after calling a patient:");
        patientQueue.displayQueue();
        System.out.println("\nNext patient to be called:");
        System.out.println(patientQueue.peekNextPatient());
    }
}
