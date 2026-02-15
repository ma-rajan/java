/*
Create a class Person with attributes name and age, and a method display(). Derive a class Employee from Person with additional attributes employeeId and salary. Use constructors and override the display() method to include all details.
*/ 
import java.util.Scanner;
class Person{

    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
        
    }
    void display(){
        System.out.println("Name is :"+name+"\n Age is: "+age);
    }
}
class Employee extends Person{
    int empid,salary,age;
    String name;
    Employee(String name,int age,int empid,int salary){
        super(name,age);
        this.empid=empid;
        this.salary=salary;
    }
    void display(){
        super.display();
        System.out.println("Employee id: "+empid+"\nSalary is: "+salary);
    }
}
public class problem25 {
    public static void main(String args[]){
            Scanner obj=new Scanner(System.in);
            System.out.print("Enter your name age employeeid and salary of person: ");
            String name;
            int age,empid,salary;
            name=obj.next();
            age=obj.nextInt();
            empid=obj.nextInt();
            salary=obj.nextInt();
            Employee e=new Employee(name, age, empid, salary);
            e.display();

    }
}
