package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen4 {
    public static void main(String[] args) {
        System.out.println("Enter a year: ");
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Enter year is Leap Year");
        } else {
            System.out.println("Enter year is Not a Leap Year");
        }
    }
}
