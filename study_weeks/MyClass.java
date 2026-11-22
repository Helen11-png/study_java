import java.util.Scanner;
class MyClass {
    public static void main(String[] args){
        System.out.println("Hello World");
        int x1=100;
        int x2=90;
        boolean f1=x1>x2;
        boolean f2=x1<x2;
        System.out.println(f1+" "+f2);
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        for (int i=0; i<=a; i++){
            for (int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();}
    }

}


