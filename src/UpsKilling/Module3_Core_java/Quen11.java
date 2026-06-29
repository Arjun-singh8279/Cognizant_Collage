package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter non-negative Integer: ");
        int n=sc.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println("factorial of a given number is: "+fact);
    }
}
