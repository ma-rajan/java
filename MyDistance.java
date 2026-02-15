/*
Write a class Distance containing private variable feet of type int and
inches of type int, suitable constructors and three methods addDistance,
subtractDistance and displayDistance for adding, subtracting and
displaying objects. Write a separate class MyDistance containing main
method to create, add, subtract and display distance objects.
*/
import java.util.Scanner;
class Distance{
    private int feet,inches;
    Distance(int f,int i){
        feet=f;
        inches=i;
        normalize();
    }
    void normalize(){
        feet+=inches/12;
        inches=inches%12;
    }
    void display(){
        System.out.println(feet+ "feet" +" "+inches+" inches");
    }

    Distance addDistance(Distance d){
        return new Distance(
            this.feet+d.feet,
            this.inches+d.inches
        );
    }

    Distance subtractDistance(Distance d){
        int d1=feet*12+inches;
        int d2=d.feet*12+d.inches;

        int diff = Math.abs(d1-d2);

        int feet=diff/12;
            diff%=12;
        int inches=diff;
        return new Distance(feet,inches);
    }
}
public class MyDistance{
    public static void main(String args[]){
        int f1,i1,f2,i2;
        Scanner obj=new Scanner(System.in);
         System.out.println("Enter First Distance ");
         System.out.print("Feet: ");
         f1=obj.nextInt();
         System.out.print("Inches: ");
         i1=obj.nextInt();
         Distance d1=new Distance(f1,i1);

         System.out.println("Enter Second Distance");
         System.out.print("Feet: ");
         f2=obj.nextInt();
         System.out.print("Inches: ");
         i2=obj.nextInt();
         Distance d2=new Distance(f2,i2);

         int choice;
         System.out.println("You have choice ");
         System.out.println("1.Add\n 2.Subtract\n 3.exit ");
         System.out.print("Enter your choice: ");
         choice=obj.nextInt();
            Distance result;
         switch(choice){
                case 1:
                    result=d1.addDistance(d2);
                    System.out.println("Sum: ");
                    result.display();
                    break;

                case 2:
                    result=d2.subtractDistance(d2);
                    System.out.println("Diff: ");
                    result.display();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice");

         }  
    }
}