package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Integer value: ");
        int n= sc.nextInt();
        System.out.print("Enter Float value: ");
        float f= sc.nextFloat();
        System.out.print("Enter Double value: ");
        double d= sc.nextDouble();
        System.out.print("Enter char value: ");
        char c= sc.next().charAt(0);
        System.out.print("Enter Boolean value: ");
        boolean b= sc.nextBoolean();

        System.out.println(n);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(b);

    }
}
