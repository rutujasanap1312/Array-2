import java.util.*;

public class q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter array data:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int product = 1;
        for (int i = 0; i < size; i++) {
            if (i % 2 == 1) {
                product = product * arr[i];
            }

        }
        System.out.println("product of odd indexed elements:" + " " + product);
    }
}
