//Write a java program yo create an array into 2*3 Array an accept elements from user

import java.util.Scanner;
public class Array {
    public static void main(String []args){
        int array[][] = new int [2][3];
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Array Elements:");
        for (int i=0;i<=2;i++){
            for(int j=0;j<=3;j++) {
                array[i][j] =  sc.nextInt();
            }
        }
        System.out.println("Array Elements:");

       for (int i=0;i<=2;i++){
            for(int j=0;j<=3;j++)
            {
                System.out.print("\t"+array[i][j]);
            }
        System.out.println();
    }
}
}
