//Write a java program to create a class accept Student name,student roll-no,and display the details of student using parameterized constructor.

import java.util.Scanner;

public class Student1 {

    int roll_no;
    String name;
    Student1(int roll_no, String name) {
        this.roll_no = roll_no;
        this.name = name;
    }

    
    void show() {
        System.out.println("Student Roll No = " + roll_no);
        System.out.println("Student Name = " + name);
    }

    public static void main(String[] args) {

        int r;
        String n;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Roll No:");
        r = sc.nextInt();

        System.out.println("Enter Student Name:");
        n = sc.next();

        Student1 s = new Student1(r, n);

        s.show();

        sc.close();
    }
}
