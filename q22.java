import java.util.*;
public class q22 {
   

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows and col:");
        int rows=sc.nextInt();
        int col=sc.nextInt();
        int arr[][]=new int[rows][col];
        System.out.println("Enter array data:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                sum=sum+arr[i][j];
               
            }
         //   System.out.println("sum"+" "+sum);
        }
         System.out.println("sum = "+" "+sum);
       
    }
}


