/*
Write a program to print the area of a rectangle by creating a class named
‘Area’ taking the value of its length and breadth as parameters of its
constructor and having a method named ‘returnArea’ which returns the
area of the rectangle. Length and breadth of rectangle are entered through
keyboard. 
*/
import java.util.Scanner;
class Area{
    int length,breadth;
    Area(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    int returnArea(){
        return length*breadth;
    }   
}
public class problem14 {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        int l,b;
        System.out.print("Enter length and breadth of rectangle: ");
        l=obj.nextInt();
        b=obj.nextInt();
        Area obj1=new Area(l,b);
        System.out.println("Area of rectangle: "+obj1.returnArea());
    }
}
