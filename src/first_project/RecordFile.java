package first_project;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class RecordFile {

    String filePath = "student.dat";
    Scanner sc = new Scanner(System.in);

    public ArrayList<Student> getAllData() {
        ArrayList<Student> list = new ArrayList<Student>();
        File f = new File(filePath);

        if (!f.exists() || f.length() == 0) {
            return list;
        }

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath));
            list = (ArrayList<Student>) in.readObject();
            in.close();
        } catch (Exception e) {
            System.out.println("Problem while reading file.");
        }

        return list;
    }

    public void saveAllData(ArrayList<Student> list) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath));
            out.writeObject(list);
            out.close();
        } catch (Exception e) {
            System.out.println("Problem while saving file.");
        }
    }

    public void addRecord() {
        ArrayList<Student> list = getAllData();

        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                System.out.println("This roll number already exists.");
                return;
            }
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        if (name.length() == 0) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student obj = new Student(roll, name, marks);
        list.add(obj);
        saveAllData(list);

        System.out.println("New record inserted.");
    }

    public void showRecords() {
        ArrayList<Student> list = getAllData();

        if (list.size() == 0) {
            System.out.println("No records available.");
            return;
        }

        System.out.println("\nRoll\tName\tMarks");
        System.out.println("--------------------------------");

        for (int i = 0; i < list.size(); i++) {
            list.get(i).printData();
        }
    }

    public void searchRecord() {
        ArrayList<Student> list = getAllData();

        if (list.size() == 0) {
            System.out.println("File is empty.");
            return;
        }

        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                System.out.println("\nStudent found:");
                System.out.println("Roll\tName\tMarks");
                System.out.println("--------------------------------");
                list.get(i).printData();
                return;
            }
        }

        System.out.println("No student found with this roll number.");
    }

    public void updateRecord() {
        ArrayList<Student> list = getAllData();

        if (list.size() == 0) {
            System.out.println("No data available.");
            return;
        }

        System.out.print("Enter roll number to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                System.out.print("Enter new name: ");
                String newName = sc.nextLine();

                System.out.print("Enter new marks: ");
                double newMarks = sc.nextDouble();

                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    return;
                }

                list.get(i).setStudentName(newName);
                list.get(i).setMarks(newMarks);

                saveAllData(list);
                System.out.println("Record updated.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void deleteRecord() {
        ArrayList<Student> list = getAllData();
        ArrayList<Student> newList = new ArrayList<Student>();

        if (list.size() == 0) {
            System.out.println("No data available.");
            return;
        }

        System.out.print("Enter roll number to delete: ");
        int roll = sc.nextInt();

        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                flag = true;
            } else {
                newList.add(list.get(i));
            }
        }

        if (flag == true) {
            saveAllData(newList);
            System.out.println("Record deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }



    public void countRecords() {
        ArrayList<Student> list = getAllData();
        System.out.println("Total students = " + list.size());
    }
}