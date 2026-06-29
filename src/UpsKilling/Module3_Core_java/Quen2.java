package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Menu:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.print("Enter your choice (1-4): ");
        int opration=sc.nextInt();
        System.out.println("Enter two number");
        System.out.print("Enter First Number: ");
        int number_one=sc.nextInt();
        System.out.print("Enter Second Number:");
        int number_second= sc.nextInt();

        switch (opration){
            case 1:
                System.out.println("Addition of two number is: "+(number_one+number_second));
                break;
            case 2:
                System.out.println("Subtraction of two number is: "+(number_one-number_second));
                break;
            case 3:
                System.out.println("Mul of two number is: "+(number_one*number_second));
                break;
            case 4:
                if(number_second==0){
                    System.out.println("Error:Division by zero is not allowed.");
                }
                else{
                    System.out.println("Division of two number is:"+(number_one/number_second));
                }
                break;
            default:
                System.out.println("Invalid opration ! please select valid opration");

        }
    }
}
