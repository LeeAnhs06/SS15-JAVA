package session15.xuatsac2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientWaitingQueue {

    private Queue<Patient> waitingQueue = new LinkedList<>();
    private int totalPatients = 0;

    public void addPatient(Patient patient) {
        waitingQueue.offer(patient);
        totalPatients++;
    }

    public Patient callNextPatient() {
        Patient p = waitingQueue.poll();
        if (p != null) totalPatients--;
        return p;
    }

    public int getTotalPatients() {
        return totalPatients;
    }
}