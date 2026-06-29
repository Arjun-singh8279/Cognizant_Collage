package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number=sc.nextInt();
        if(number%2==0){
            System.out.println("Enter number is even ThankYou!");
        }
        else{
            System.out.println("Enter number is odd ThankYou!");
        }

    }
}
