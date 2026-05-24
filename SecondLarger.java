
public class SecondLarger {

    public static void main(String[] args) {
        int arr[] = {2, 3, 4, 5, 6, 7, 8};
        int largerNum = arr[0];
        int SecondLarger=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largerNum) {
              SecondLarger=largerNum;
                largerNum = arr[i];
            }
        }
        if(SecondLarger*2<=largerNum){
          System.out.println("1");
           }else{
            System.out.println("-1");
           }
        System.out.println("Second larger" + SecondLarger);
        System.out.println("First larger" + largerNum);
    }

}
