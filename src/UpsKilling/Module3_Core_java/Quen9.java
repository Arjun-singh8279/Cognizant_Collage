package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Student Marks: ");
        int marks=sc.nextInt();
        if(marks>=90 && marks<=100){
            System.out.println("A");
        }
        else if(marks >=80 && marks<=89){
            System.out.println("B");
        }
        else if(marks >=70 && marks<=79){
            System.out.println("C");
        }
        else if(marks >=60 && marks<=69){
            System.out.println("D");
        }
        else if(marks<60){
            System.out.println("F");
        }
    }
}
