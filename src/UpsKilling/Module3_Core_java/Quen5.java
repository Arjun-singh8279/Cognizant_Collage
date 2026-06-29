package UpsKilling.Module3_Core_java;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Quen5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a numer: ");
        int n=sc.nextInt();
        System.out.println("Multiplication table of a given number is: "+n);
        for(int i=1;i<=10;i++){
            System.out.println(i*n);
        }
    }
}
