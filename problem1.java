/*Write a program that takes the user to provide a single character from the
alphabet. Print vowel or consonant, depending on the user input. If the
user input is not a letter between a and z or A and Z), or is a string of
length>1, print an error message. */
import java.util.Scanner;
public class problem1 {
    public static void main(String args[]){
        String st;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter a input: ");
        st=obj.next();
        if(st.length()!=1){
            System.out.println("Error please enter a character");
        }else{
            char ch;
            ch=st.charAt(0);
            if((ch>='a' || ch<='z') && (ch>='A' || ch<='Z')){
                if((ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')||(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')){
                    System.out.println(ch+ " : is a vowel letter");
                }else{
                    System.out.println(ch+" : is a consonent letter ");
                }
            }else{
                System.out.println("Error please enter a character");
            }
            }
        }
    }  

