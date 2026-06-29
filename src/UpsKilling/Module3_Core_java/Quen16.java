package UpsKilling.Module3_Core_java;

import java.util.*;

public class Quen16 {
    public static String revrse(String sr){
        StringBuilder s=new StringBuilder(sr);
        return s.reverse().toString();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");
        String st=sc.nextLine();
        st=st.trim();
        st=st.toLowerCase();
        if(revrse(st).equals(st)){
            System.out.println("Given string is palindrome:");
        }
        else{
            System.out.println("Given sting is not palindrome:");
        }

    }
}
