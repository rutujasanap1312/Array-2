import java.util.*;
public class q24 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter rows and cols:");
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int arr[][]=new int[rows][cols];
        System.out.println("Enter data:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                 arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<arr[i].length;j++){
                  if((i+1)%2!=0){
                    sum=sum+arr[i][j];
                  }
            }
            if(sum!=0){
            System.out.println("sum of rows"+ (i+1)+"="+sum);
            }
        }
    }
}
