import java.util.*;
public class q30 {

  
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
        
          System.out.println("corner elements:");
              System.out.println(arr[0][0]);              // Top-left
        System.out.println(arr[0][cols - 1]);        // Top-right
        System.out.println(arr[rows - 1][0]);       // Bottom-left
        System.out.println(arr[rows - 1][cols - 1]); // Bottom-right
    }
       
             


    }





