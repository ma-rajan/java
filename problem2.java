/*Write a program in java to display the multiplication table 
of a given integer.*/
import java.util.Scanner;
public class problem2 {
    public static void main(String args[]){

        int n,i=1;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter a number: ");
        n=obj.nextInt();
        while(i<=10){
            System.out.println(n+"x"+i+"="+(n*i));
            i++;
        }
    }
}
