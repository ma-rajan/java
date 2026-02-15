/*
Write a program called Fibonacci to print the first 20 fibonacci numbers.
Also compute their average.
*/
import java.util.Scanner;
public class problem5 {
    public static void main(String args[]){
        int i,s=0,f=0,a=0,b=1,c;
        System.out.println("Fibonacci numbers are: ");
        for(i=0;f!=20;i++){
            System.out.print(a+"\t");
            s=s+a;
            f++;
            c=a+b;
            a=b;
            b=c;
        }
        System.out.println();
        double avg;
        avg=s/20.0;
        System.out.println("Average of fibonacci series is: "+avg);

    }       
}
