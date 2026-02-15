/*
Write a program to print the area and perimeter of a triangle having sides
of 3,4 and 5 units by creating a class named ‘Triangle’ without any
parameter in its constructor. 
*/
class Triangle{
    int a,b,c;
    Triangle(){
        a=3;
        b=4;
        c=5;
    }
    void area(){
        double s=(a+b+c)/2.0;
        double area=Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println("Area of triangle: "+area);
    }
    void perimeter(){
        int p=a+b+c;
        System.out.println("Perimeter of triangle: "+p);
    }
}
public class problem13 {
    public static void main(String args[]){
        Triangle obj=new Triangle();
        obj.area();
        obj.perimeter();

    }
}
