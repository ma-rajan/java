/*
Write a program to illustrate pass by value and pass by reference.
*/

//passByValue example
/* 
class PassByValue{
    void display(int x){
        x=x+5;
        System.out.println("Outside: "+x);
    }
}
public class problem18 {
    public static void main(String args[]){
        int x=10;
        PassByValue obj=new PassByValue();
        obj.display(x);
        System.out.println("inside: "+x);
    }
}
*/


//passByReference
class PassByReference {
    String name;  // make it a field of the class

    void call() {
        name = "Ranjana"; // modifies the object's field
    }
}

public class problem18 {
    public static void main(String args[]) {
        PassByReference obj = new PassByReference();
        obj.name = "Rajan"; // initial value

        System.out.println("Before method call: " + obj.name);

        obj.call(); // modify the object

        System.out.println("After method call: " + obj.name);
    }
}
