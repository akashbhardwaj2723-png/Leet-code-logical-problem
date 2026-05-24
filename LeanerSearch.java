import java.util.Scanner;

public class LeanerSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Array size lo
        System.out.println("Enter size of array:");
        int size = sc.nextInt();

        int arr[] = new int[size];

        // Step 2: Array elements input lo
        System.out.println("Enter array elements:");
        for (int j = 0; j < arr.length; j++) {
            arr[j] = sc.nextInt();
        }

        // Step 3: Key input lo
        System.out.println("Enter your key number:");
        int key = sc.nextInt();

        // Step 4: Linear search
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Index: " + i);
            }
        }

        System.out.println("Key element: " + key);
    }
}