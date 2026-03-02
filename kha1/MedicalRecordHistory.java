package session15.kha1;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> history;

    public MedicalRecordHistory() {
        this.history = new Stack<>();
    }

    public void addEdit(EditAction action) {
        history.push(action);
    }

    public EditAction undoEdit() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }

    public EditAction getLatestEdit() {
        if (!history.isEmpty()) {
            return history.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("No edit history available.");
        } else {
            System.out.println("Edit History:");
            for (EditAction action : history) {
                System.out.println(action);
            }
        }
    }
}
