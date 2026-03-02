package session15.xuatsac1;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases;

    public EmergencyCaseQueue() {
        cases = new LinkedList<>();
    }
    public void addCase(EmergencyCase c) {
        cases.offer(c);
    }
    public EmergencyCase getNextCase() {
        return cases.poll();
    }

    public boolean isEmpty() {
        return cases.isEmpty();
    }
}