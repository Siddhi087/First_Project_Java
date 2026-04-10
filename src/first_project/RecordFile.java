package first_project;

import java.io.*;

import java.util.ArrayList;

public class RecordFile {

    String filePath = "student.dat";

    // ADD
    public void addRecord() throws Exception {
        ArrayList<Student> list = getAllData();

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter roll: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                System.out.println("Roll already exists");
                return;
            }
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(roll, name, marks);
        list.add(s);

        writeData(list);
        System.out.println("Record added");
    }

    // GET ALL
    public ArrayList<Student> getAllData() throws Exception {
        File f = new File(filePath);
        ArrayList<Student> list = new ArrayList<Student>();

        if (!f.exists() || f.length() == 0) {
            return list;
        }

        ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath));
        list = (ArrayList<Student>) in.readObject();
        in.close();

        return list;
    }

    // WRITE
    public void writeData(ArrayList<Student> list) throws Exception {
        FileOutputStream fos = new FileOutputStream(filePath);
        ObjectOutputStream out = new ObjectOutputStream(fos);

        out.writeObject(list);

        out.close();
        fos.close();
    }

    // VIEW
    public void showRecords() throws Exception {
        ArrayList<Student> list = getAllData();

        if (list.size() == 0) {
            System.out.println("No data");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            list.get(i).printData();
        }
    }

    // SEARCH
    public void searchRecord() throws Exception {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter roll: ");
        int roll = sc.nextInt();

        ArrayList<Student> list = getAllData();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                list.get(i).printData();
                return;
            }
        }

        System.out.println("Not found");
    }

    // UPDATE
    public void updateRecord() throws Exception {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter roll: ");
        int roll = sc.nextInt();
        sc.nextLine();

        ArrayList<Student> list = getAllData();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {

                System.out.print("Enter new name: ");
                String name = sc.nextLine();

                System.out.print("Enter new marks: ");
                double marks = sc.nextDouble();

                list.get(i).setStudentName(name);
                list.get(i).setMarks(marks);

                writeData(list);
                System.out.println("Updated");
                return;
            }
        }

        System.out.println("Not found");
    }

    // DELETE
    public void deleteRecord() throws Exception {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter roll: ");
        int roll = sc.nextInt();

        ArrayList<Student> list = getAllData();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRoll() == roll) {
                list.remove(i);
                writeData(list);
                System.out.println("Deleted");
                return;
            }
        }

        System.out.println("Not found");
    }

    // SORT
    public ArrayList<Student> sortByMarks() throws Exception {
        ArrayList<Student> list = getAllData();

        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getMarks() < list.get(j + 1).getMarks()) {

                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        return list;
    }

    // COUNT
    public void countRecords() throws Exception {
        ArrayList<Student> list = getAllData();
        System.out.println("Total = " + list.size());
    }
}
