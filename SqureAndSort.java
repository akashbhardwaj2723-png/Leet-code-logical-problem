

public class SqureAndSort {
    public static void main(String[] args) {

        int arr[] = {-4, -1, 0, 3, 10};
        int n = arr.length;

        int result[] = new int[n];

        int left = 0;
        int right = n - 1;
        int pos = n - 1;

        while (left <= right) {

            int leftSq = arr[left] * arr[left];
            int rightSq = arr[right] * arr[right];

            if (leftSq > rightSq) {
                result[pos] = leftSq;
                left++;
            } else {
                result[pos] = rightSq;
                right--;
            }
            pos--;
        }
        for (int i = 0; i <result.length; i++) {
            System.out.print(result[i]+" ");
        }
    }
}