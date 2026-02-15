/*
Write a program to find factorial of given number by using recursion
*/
import java.util.Scanner;
public class problem17 {

    int fact(int n){
        if(n==0){
            return 1;
        }else{
            return n*fact(n-1);
        }
    }
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int n;
        System.out.print("Enter a number: ");
        n=obj.nextInt();
        problem17 obj1=new problem17();
        System.out.println("Factorial of "+n+" is: "+obj1.fact(n));
    }
}
