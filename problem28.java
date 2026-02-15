/*
Write java program to illustrate the concept of NullPointerException and NumberFormatException 
*/
public class problem28 {
    public static void main(String args[]){
        // NullPointerException
        try {
            String st = null; 
            System.out.println(st.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e);
        }

        // NumberFormatException
        try {
            String name = "Banana";
            int n = Integer.parseInt(name); 
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e);
        }
    }
}
