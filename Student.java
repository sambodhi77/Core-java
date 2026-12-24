// Write a java program to create a class student and accept student data student R0ll_no student city and  display all student data
import java.util.Scanner; 
public class Student {
    int roll_no;
    String city,name;
    Scanner sc = new Scanner(System.in);
    void accept()
    {
        System.out.println("Enter Student roll_no:");
        roll_no = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student name:");
        name= sc.nextLine();
        System.out.println("Enter Student City name:");
        city = sc.nextLine();
        
    }
       void show()
       {
        System.out.println("Student roll_no="+roll_no);
         System.out.println("Student name="+name);
         System.out.println("Student City ="+city );
       }

       public static void main(String []args)
       {
        Student s =  new Student();
        s.accept();
        s.show();

       }
}
