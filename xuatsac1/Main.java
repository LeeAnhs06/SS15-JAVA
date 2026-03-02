package session15.xuatsac1;

public class Main {
    public static void main(String[] args) {
        EmergencyCaseQueue queue = new EmergencyCaseQueue();
        Patient p1 = new Patient("P001", "Nguyễn Văn A");
        Patient p2 = new Patient("P002", "Trần Thị B");
        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);
        queue.addCase(case1);
        queue.addCase(case2);

        System.out.println("=== Danh sách chờ ===");

        while (!queue.isEmpty()) {
            EmergencyCase current = queue.getNextCase();
            System.out.println("\nĐang xử lý: " + current.getPatient());
            current.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "10:00"));
            current.addStep(new TreatmentStep("Chẩn đoán ban đầu", "10:05"));
            current.addStep(new TreatmentStep("Tiêm thuốc", "10:10"));

            current.displaySteps();
            System.out.println("\n>>> Phát hiện sai sót! Undo bước gần nhất...");
            TreatmentStep undone = current.undoStep();
            System.out.println("Đã hủy: " + undone);

            System.out.println("\nSau khi Undo:");
            current.displaySteps();
        }

        System.out.println("\n=== Hết bệnh nhân ===");
    }
}