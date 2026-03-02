package session15.xuatsac1;

import java.util.Stack;

public class EmergencyCase {
    private Patient patient;
    private Stack<TreatmentStep> steps;

    public EmergencyCase(Patient patient) {
        this.patient = patient;
        this.steps = new Stack<>();
    }

    public Patient getPatient() {
        return patient;
    }
    public void addStep(TreatmentStep step) {
        steps.push(step);
    }
    public TreatmentStep undoStep() {
        if (!steps.isEmpty()) {
            return steps.pop();
        }
        return null;
    }
    public void displaySteps() {
        if (steps.isEmpty()) {
            System.out.println("Chưa có bước xử lý nào.");
            return;
        }

        System.out.println("Các bước xử lý của bệnh nhân " + patient.getName() + ":");
        for (TreatmentStep step : steps) {
            System.out.println(step);
        }
    }
}