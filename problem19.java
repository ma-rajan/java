/*
Create a java class Time with three attribute hours, minutes and
seconds. Use appropriate constructors to initialize instance variable. Use
methods to display time in HH:MM:SS format, add and subtract two
time object. Implement the class to add, subtract and display time object. 
*/
import java.util.Scanner;
class Time{
    int hours,minutes,seconds;
    Time(int h,int m,int s){
        hours=h;
        minutes=m;
        seconds=s;
        normalize();
    }
    void normalize(){
        minutes+=seconds/60;
        seconds=seconds%60;
        hours+=minutes/60;
        minutes=minutes%60;
    }
    void display(){
        System.out.printf("%02d:%02d:%02d\n",hours,minutes,seconds);
    }

    Time add(Time t){
        return new Time(
            this.hours+t.hours,
            this.minutes+t.minutes,
            this.seconds+t.seconds
        );
    }

    Time sub(Time t){
        int t1=hours*3600+minutes*60+seconds;
        int t2=t.hours*3600+t.minutes*60+t.seconds;

        int diff = Math.abs(t1-t2);
        int hours=diff/3600;
        diff%=3600;
        int minutes=diff/60;
        diff%=60;
        int seconds=diff;
        return new Time(hours,minutes,seconds);
    }

    public static void main(String args[]){
        int h1,m1,s1,h2,m2,s2;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter First Time:");
        System.out.print("hours: ");
        h1=obj.nextInt();
        System.out.print("minutes: ");
        m1=obj.nextInt();
        System.out.print("seconds: ");
        s1=obj.nextInt();
        Time t1=new Time(h1,m1,s1);

        System.out.println("Enter Second Time: ");
        System.out.print("hours: ");
        h2=obj.nextInt();
        System.out.print("minutes: ");
        m2=obj.nextInt();
        System.out.print("seconds: ");
        s2=obj.nextInt();
        Time t2=new Time(h2,m2,s2);

        int choice;
        System.out.println("You have choices:");
        System.out.println("1.Add\n 2.Sub\n 3.exit");
        System.out.print("Enter your choice: ");
        choice=obj.nextInt();

        Time result;
        switch(choice){
            case 1: 
                result=t1.add(t2);
                System.out.println("Sum: ");
                result.display();
                break;
            
            case 2:
                result=t1.sub(t2);
                System.out.println("Sub: ");
                result.display();
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice");
        }

    }
}
