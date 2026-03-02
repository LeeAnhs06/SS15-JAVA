package session15.gioi1;

public class Main {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();
        String[] actions = {"PUSH", "PUSH", "POP", "POP"};
        boolean isValid = checker.checkProcess(actions);
        System.out.println("Process is valid: " + isValid);
        checker.reset();
    }
}
