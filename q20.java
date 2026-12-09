import java.util.*;
public class q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
      
        int max=arr[0];
        //int num=sc.nextInt();
        for(int i=0;i<size;i++){
            if(arr[i]> max){
                max=arr[i];
             
            }
        }
        System.out.println("minimum number :"+" "+max);
     }
}




