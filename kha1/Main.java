package session15.kha1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Edit");
            System.out.println("2. Undo Edit");
            System.out.println("3. View Latest Edit");
            System.out.println("4. Display History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter edit description: ");
                    String description = scanner.nextLine();
                    System.out.print("Enter edit time: ");
                    String time = scanner.nextLine();
                    break;
                case 2:
                    EditAction undone = history.undoEdit();
                    if (undone != null) {
                        System.out.println("Undone edit: " + undone);
                    } else {
                        System.out.println("No edits to undo.");
                    }
                    break;
                case 3:
                    EditAction latest = history.getLatestEdit();
                    if (latest != null) {
                        System.out.println("Latest edit: " + latest);
                    } else {
                        System.out.println("No edits available.");
                    }
                    break;
                case 4:
                    history.displayHistory();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
