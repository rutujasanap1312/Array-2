import java.util.*;
public class q23 {
  
   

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
        
       
        for(int i=0;i<arr.length;i++){
            int row1=0;
            for(int j=0;j<arr[i].length;j++){
                row1=row1+arr[i][j];
               

               
            }
             System.out.println("sum of the row"+(i+1)+"="+row1);
          
            

        }
   //     System.out.println("sum of the row"+(i+1)+"="+row1);
     
          
            

       //  System.out.println("sum = "+" "+sum);
       
    }
}




