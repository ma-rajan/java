
/*
Write a java program to find simple interest. Use command line 
argument to take input. 
*/
public class problem3 {
    public static void main(String args[]){
        int p,r,t;
        p=Integer.parseInt(args[0]);
        r=Integer.parseInt(args[1]);
        t=Integer.parseInt(args[2]);

        System.out.println("Simple interest is: "+(p*t*r)/100);
    }
}
