/*
Write a java program to print first n prime numbers. 
*/
import java.util.Scanner;
public class problem8 {
    public static void main(String args[]){
        int n,i,c=0,f=0,j;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter no of prime numbers you went: ");
        n=obj.nextInt();
        for(i=1;c!=n;i++){
            f=0;
            for(j=1;j<=i;j++){
                if(i%j==0){
                    f++;
                }
            }
            if(f==2){
                System.out.print(i+" ");
                c++;
            }
          
        }

    }   
}
