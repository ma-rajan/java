/*
Write a program to display area and volume of sphere. Area=4𝜋𝑟2
Volume= 4/3 *3.14*r*r*r
*/
import java.util.Scanner;
public class problem6 {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int r;
        System.out.print("Enter a radius: ");
        r=obj.nextInt();
        System.out.println("Area of sphere :"+(4*3.14*r*r));
        System.out.println("Volume of sphere :"+((4.0/3)*3.14*r*r*r));
    }
}
