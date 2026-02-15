/*
Create a class named ‘Rectangle’ with two data members ‘length’ and
‘breadth’ and two methods to print the area and perimeter of the rectangle
respectively. Its constructor having parameters for length and breadth is
used to initialize length and breadth of the rectangle.
Let call ‘square’ inherit the ‘Rectangle’ class with its constructor having
a parameter for its side (suppose s) calling the constructor of its parent
class as ‘super(s,s)’. print the area and perimeter of a rectangle and a
square. 
*/import java.util.Scanner;

class Rectangle2 {
    int length, breadth;

    // Constructor
    Rectangle2(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        System.out.println("Area: " + (length * breadth));
    }

    void perimeter() {
        System.out.println("Perimeter: " + (2 * (length + breadth)));
    }
}

// Square inherits Rectangle
class Square extends Rectangle2 {

    // Constructor calling parent constructor
    Square(int s) {
        super(s, s);
    }
}

public class problem22 {
    public static void main(String args[]) {

        Scanner obj = new Scanner(System.in);

        // Rectangle input
        System.out.print("Enter length and breadth of rectangle: ");
        int l = obj.nextInt();
        int b = obj.nextInt();

        Rectangle2 r = new Rectangle2(l, b);
        System.out.println("\nRectangle:");
        r.area();
        r.perimeter();

        // Square input
        System.out.print("\nEnter side of square: ");
        int s = obj.nextInt();

        Square sq = new Square(s);
        System.out.println("\nSquare:");
        sq.area();
        sq.perimeter();
    }
}
