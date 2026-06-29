package UpsKilling.Module3_Core_java;

import java.util.Scanner;

public class Quen15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String st=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        for(int i=st.length()-1;i>=0;i--){
            sb.append(st.charAt(i));
        }
        System.out.println("Reversed String is: "+sb);

    }
}
