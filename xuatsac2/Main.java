package session15.xuatsac2;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== PATIENT WAITING QUEUE ===");
        PatientWaitingQueue waitingQueue = new PatientWaitingQueue();

        waitingQueue.addPatient(new Patient("P01", "Nguyen Van A", 30, "Male"));
        waitingQueue.addPatient(new Patient("P02", "Tran Thi B", 25, "Female"));

        System.out.println("Total patients: " + waitingQueue.getTotalPatients());
        System.out.println("Calling: " + waitingQueue.callNextPatient().getName());
        System.out.println("Remaining: " + waitingQueue.getTotalPatients());

        System.out.println("\n=== MEDICAL RECORD HISTORY ===");
        MedicalRecordHistory history = new MedicalRecordHistory("R001");

        history.addEdit(new EditAction("Update diagnosis", "Dr. Minh"));
        history.addEdit(new EditAction("Add prescription", "Dr. Minh"));

        System.out.println("Undo last edit...");
        history.undoLastEdit();

        System.out.println("\n=== TICKET SYSTEM ===");
        TicketSystem ticketSystem = new TicketSystem();

        ticketSystem.issueTicket();
        ticketSystem.issueTicket();

        System.out.println("Calling ticket: " + ticketSystem.callNext().getTicketNumber());

        System.out.println("\n=== UNDO MANAGER ===");
        UndoManager undoManager = new UndoManager(5);

        undoManager.addAction(new InputAction("name", "A", "B"));
        undoManager.addAction(new InputAction("age", "20", "21"));

        System.out.println("Undo input action...");
        undoManager.undo();
    }
}
