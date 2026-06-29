package UpsKilling.Module3_Core_java;

public class Quen12 {
    public int add(int a,int b){
        return a+b;
    }
    public double add(double a,double b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return  a+b+c;
    }
    public static void main(String[] args) {
            Quen12 p=new Quen12();
        System.out.println(p.add(4,5));
        System.out.println(p.add(4.5,5.6));
        System.out.println(p.add(2,2,2));
    }
}
