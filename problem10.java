/*
Write a java program to initialize and display jagged array element with
sum of each row
*/
public class problem10 {
    public static void main(String args[]){
        int i,j,s=0;
        int arr[][]={
            {5,2,1},
            {6,4,3,1},
            {8,4}
        };
        for(i=0;i<arr.length;i++){
            s=0;
            for(j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
                s=s+arr[i][j];
            }
            System.out.println("    ->Sum of "+(i+1)+" row is: "+s);
        }
    }
}
