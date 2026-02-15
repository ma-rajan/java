/*
Write a program to illustrate the use of Exception handling.
*/

public class problem27 {
    public static void main(String args[]){
        //ArithmeticException
        try{
            int a=5,b=0;
            System.out.println(a/b);
        }
        catch(ArithmeticException e){
            System.out.println("Can not divide with zero");
        }

        //NullPointerException
        try{
            String st="";
            System.out.println(st.toUpperCase());
        }
        catch(NullPointerException e){
            System.out.println(e);
        }

        //NumberFormatException
        try{
            String name="Apple";
            int n=Integer.parseInt(name);
            System.out.println(n);
        }
        catch(NumberFormatException e){
            System.out.println(e);
        }

        //ArrayIndexOutOfBoundsException
        try{
            int arr[]={1,2,5};
            System.out.println(arr[3]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }

        finally{
            System.out.println("Progarm executed..!");
        }
    }
}
