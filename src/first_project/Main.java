package first_project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        RecordFile rf = new RecordFile();
        int choice;

        do {
            System.out.println("\n====== STUDENT FILE HANDLING SYSTEM ======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Count Total Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    rf.addRecord();
                    break;

                case 2:
                    rf.showRecords();
                    break;

                case 3:
                    rf.searchRecord();
                    break;

                case 4:
                    rf.updateRecord();
                    break;

                case 5:
                    rf.deleteRecord();
                    break;

                case 6:
                    rf.countRecords();
                    break;

                case 7:
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Wrong choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
