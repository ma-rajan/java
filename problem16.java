/*
Write a program to print the area of two rectangles having sides (4,5) and
(5,8) respectively by creating a class named ‘Rectangle’ with a method
name ‘Area’ which returns the area, length and breadth passed as
parameters to its constructor. 
*/
class Rectangle{
    int l,b;
    Rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }
    int Area(){
        return l*b;
    }

}
public class problem16 {
    public static void main(String args[]){
        Rectangle obj1=new Rectangle(4,5);
        
        Rectangle obj2=new Rectangle(5,8);
        
        System.out.println("Area of first rectangle: "+obj1.Area());
        System.out.println("ARea of second rectangle: "+obj2.Area());
    }
}
