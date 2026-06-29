package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of element in array: ");
        int n=sc.nextInt();
        System.out.print("Enter element of array: ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        System.out.println("sum of array element is: "+sum);
        System.out.println("avg of array element is: "+sum/n);
    }
}
