/*
Write a java program to create base class Fruit which has name, taste and
size as its attributes and method called eat() which describe name and its
taste. Inherit the same in two other class Apple and Orange and override
the eat() method to represent each fruit taste.
*/
class Fruit{
    String name,test;
    int size;
    Fruit(String name ,String test,int size){
        this.name=name;
        this.test=test;
        this.size=size;
    }
    void eat(){
        System.out.println(name +" "+test);
    }
}
class Apple extends Fruit{
    Apple(){
       super("Apple","Sweet",25);
    }
    void eat(){
        System.out.println("Apple size is "+ size+"g");
    }
}
class Orange extends Fruit{
    Orange(){
        super("Orange","Sower",35);
    }
    void eat(){
        System.out.println("Orange size is "+size+"g");
    }
}
public class problem24 {
    public static void main(String args[]){
        Apple obj1=new Apple();
        Orange obj2=new Orange();
        obj1.eat();
        obj2.eat();
    }
}
