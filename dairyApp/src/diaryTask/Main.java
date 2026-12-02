package diaryTask;

import java.util.Scanner;

public class Main {

    private Diary diary;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Main main = new Main();

        System.out.println("===== WELCOME TO YOUR DIARY =====");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        main.diary = new Diary(username, password);

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n===== DIARY MENU =====");
            System.out.println("1. Unlock Diary");
            System.out.println("2. Lock Diary");
            System.out.println("3. Create Entry");
            System.out.println("4. Find Entry");
            System.out.println("5. Update Entry");
            System.out.println("6. Delete Entry");
            System.out.println("7. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    if (main.diary.isLocked()) {
                        System.out.println("Diary is already unlocked.");
                    } else {
                        System.out.print("Enter password: ");
                        String enteredPassword = input.nextLine();

                        main.diary.unLockDiary(enteredPassword);
                        System.out.println("Diary unlocked successfully.");
                    }
                    break;

                case 2:
                    if (!main.diary.isLocked()) {
                        System.out.println("Diary is already locked.");
                    } else {
                        main.diary.lockDiary();
                        System.out.println("Diary locked successfully.");
                    }
                    break;

                case 3:
                    if (!main.diary.isLocked()) {
                        System.out.println("Please unlock your diary first.");
                    } else {
                        System.out.print("Enter title: ");
                        String title = input.nextLine();

                        System.out.print("Enter body: ");
                        String body = input.nextLine();

                        Entry entry = main.diary.createEntry(title, body);

                        System.out.println("Entry created successfully!");
                        System.out.println("Entry ID: " + entry.getId());
                    }
                    break;

                case 4:
                    if (!main.diary.isLocked()) {
                        System.out.println("Please unlock your diary first.");
                    } else {
                        System.out.print("Enter entry ID: ");
                        int id = input.nextInt();

                        Entry foundEntry = main.diary.findEntryById(id);

                        System.out.println("Entry found!");
                        System.out.println("ID: " + foundEntry.getId());
                        System.out.println("Title: " + foundEntry.getTitle());
                    }
                    break;

                case 5:
                    if (!main.diary.isLocked()) {
                        System.out.println("Please unlock your diary first.");
                    } else {
                        System.out.print("Enter entry ID: ");
                        int updateId = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter new title: ");
                        String newTitle = input.nextLine();

                        System.out.print("Enter new body: ");
                        String newBody = input.nextLine();

                        main.diary.updateEntry(
                                updateId, newTitle, newBody
                        );

                        System.out.println("Entry updated successfully!");
                    }
                    break;

                case 6:
                    if (!main.diary.isLocked()) {
                        System.out.println("Please unlock your diary first.");
                    } else {
                        System.out.print("Enter entry ID: ");
                        int deleteId = input.nextInt();

                        main.diary.deleteEntry(deleteId);

                        System.out.println("Entry deleted successfully!");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using your diary!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
