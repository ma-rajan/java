/*
Write a program to print the area and perimeter of a triangle having sides
of 3, 4 and 5 units by creating a class named ‘Triangle’ with constructor
having the three sides as its parameters.
*/

class Triangle1{
    int a,b,c;
    Triangle1(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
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
public class problem15 {
    public static void main(String args[]){
        Triangle1 obj=new Triangle1(3,4,5);
        obj.area();
        obj.perimeter();
    }
}
