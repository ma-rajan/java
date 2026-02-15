/*
Create a class named ‘Student ‘ with String variable ‘name’ and integer
variable ‘rollno’. Assign the value of rollno as ‘2 and that of name as
“John” by creating an object of the class Student. 
*/
class Student{
    String name;
    int rollno;
    Student(){
        name="John";
         rollno=2;
    }
    void display(){
        System.out.println("Name is :"+name+"\n"+"Rollno is :"+rollno);
    }
}
public class problem11 {
    public static void main(String args[]){
        Student obj=new Student();
        obj.display();
    }
}
