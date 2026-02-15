/*
Write a program to implement multiple inheritance using interface.
*/
import java.util.Scanner;
interface area{
    void area();
}
interface perimeter{
    void perimeter();
}
class rectangle implements area,perimeter{
    int l,b;
    rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }
    public void area(){
        System.out.println("Area of rectangle: "+(l*b));
    }
   public void perimeter(){
        System.out.println("Perimeter of rectangle: "+(2*(l+b)));
    }
}
public class problem26 {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter the length and breadth of rectangle: ");
        int l,b;
        l=obj.nextInt();
        b=obj.nextInt();
        rectangle obj1=new rectangle(l, b);
        obj1.area();
        obj1.perimeter();
    }
}
