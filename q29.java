import java.util.*;
public class q29 {
  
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
        int sum1=0;
        int sum2=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(i==j){
                    sum1=sum1+arr[i][j];
                }
                if(i+j==rows-1){
                    sum2=sum2+arr[i][j];
                }
            }
        }
        int product=sum1*sum2;
        System.out.println("sum of the primary diagonal="+sum1);
           System.out.println("sum of the secondary diagonal="+sum2);

              System.out.println("product of the primary & secondary diagonal="+product);


    }
}


