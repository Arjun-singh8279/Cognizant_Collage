package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Integer number: ");
        int n=sc.nextInt();
        System.out.println("Enter Double type number: ");
        double d=sc.nextDouble();

        System.out.println("Type cast double to int:"+(int)d);
        System.out.println("Type cast int to double:"+(double)n);

    }
}
