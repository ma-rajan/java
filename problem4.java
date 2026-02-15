/*
Write a program to accept two numbers and display their sum using
command-line arguments.
*/
import java.util.Scanner;
public class problem4 {
    public static void main(String args[]){
        int a,b;
        a=Integer.parseInt(args[0]);
        b=Integer.parseInt(args[1]);
        System.out.println("Sum of two number is: "+(a+b));
    }   
}
