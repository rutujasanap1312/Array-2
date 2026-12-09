import java.util.*;
public class q28 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter rows and cols:");
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int arr[][]=new int [rows][cols];
        System.out.println("Enter array data:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(i+j==rows-1){
                    sum=sum+arr[i][j];
                }
            }
        }
        System.out.println("sum of the secondary diagonal="+sum);
    }
}
