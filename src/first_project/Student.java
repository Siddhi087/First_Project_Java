package first_project;

import java.io.Serializable;

public class Student implements Serializable {
    int roll;
    String studentName;
    double marks;

    public Student(int roll, String studentName, double marks) {
        this.roll = roll;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getRoll() {
        return roll;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getMarks() {
        return marks;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void printData() {
        System.out.println(roll + "\t" + studentName + "\t" + marks);
    }
}