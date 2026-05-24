public class BS {
    public static void main(String[] args) {

        int arr[] = {2,4,10,12,17};
        int low = 0;
        int high = arr.length - 1;
        int target = 10;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                System.out.println("Target found at index: " +mid);
                return;
            }

            else if (arr[mid] > target) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        System.out.println("Target not found");
    }
}