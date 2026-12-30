//write a java program to create 3*3 two matrix and accept element from user and to add the both matrix element and show

import java.util.Scanner;
public class Array1{
    public static void main(String []args){
        int m1[][] = new int [3][3];
        int m2[][] = new int [3][3];
        int m3[][] = new int [3][3];

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first matrix Elements:");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                m1[i][j] = sc.nextInt();

            }
        }

        System.out.println("Enter second matrix elements:");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                m2[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<3;i++){
             for(int j=0; j<3; j++){
                m3[i][j] = m1[i][j]+m2[i][j];
        }
    }
    System.out.println("Matrix sum are:\n");
    for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                System.out.println("\t"+m3[i][j]);
            }


        System.out.println();
        
        
        }


      
    } 
}