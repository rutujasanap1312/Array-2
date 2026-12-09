import java.util.*;
public class q18 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter array data:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array elements:");
        for(int i=0;i<size;i++){
            if(arr[i]>5 && arr[i]<9){
                System.out.println(arr[i]+"is greater than 5"+"but less than  9 ");
            }
        }
     }
}
