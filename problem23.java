/*
Create a class named ‘Shape’ with a method to print “This is shape”. Then
create two other classes named ‘Rectangle’, ‘Circle’ inheriting the Shape
class, both having a method to print “This is rectangular shape” and “This
is circular shape” respectively. Create a subclass ‘Square’ of ‘Rectangle’
having a method to print “Square is a rectangle”. Now call the method of
‘Shape’ and ‘Rectangle’ class by the object of ‘Square’ class.
*/class Shape{
    void display1(){
        System.out.println("This is shape");
    }
}

class Rectangle4 extends Shape{
    void display2(){
        System.out.println("This is rectangular shape");
    }
}

class Circle extends Shape{
    void display3(){
        System.out.println("This is circular shape");
    }
}

class Square extends Rectangle4{
    void display4(){
        System.out.println("Square is a rectangle");
    }
}

public class problem23 {
    public static void main(String args[]){
        Square obj = new Square();

    
        obj.display1();

     
        obj.display2();
    }
}
