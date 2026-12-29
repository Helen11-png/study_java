import java.util.Scanner;
class MyClass {
    public static void main(String[] args){
        for (int i=1; i<366; i++){
            if (365%i==0){
                System.out.println(i+" "+365/i);
            }
        }

    }

}


