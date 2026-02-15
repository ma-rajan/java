/*
Write a java program to implement method overloading concept.
*/
import java.util.Scanner;
class MethodOverloading{
    void area(int l,int b){
        System.out.println("Area of rectangle: "+(l*b));
    }
    void area(double r){
        System.out.println("Area of circle: "+(3.14*r*r));
    }

}
public class problem12 {
    public static void main(String args[]){
     
        Scanner obj1=new Scanner(System.in);
        int l,b;
        double r;
        System.out.print("Enter the length and breadth of rectangle: ");
        l=obj1.nextInt();
        b=obj1.nextInt();
        System.out.print("Enter the radius of circle: ");
        r=obj1.nextDouble();
        MethodOverloading obj=new MethodOverloading();
        obj.area(r);
        obj.area(l,b);
    }
}
