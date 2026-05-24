public class SumNumRetIndex{
  public static void main(String[] args) {
      int arr[]={1,2,3,4,5,6,7};
      int target=10;
      int left =0;
      int right=arr.length-1;
      while(left<right){
        int sum=arr[left]+arr[right];
        if(sum==target){
          System.out.println("Index:"+left+" "+right);
          return;
        }
        else if(sum<target){
          left++;
        }
        else{
          right++;
        }
      }
      System.out.println("No Pair found");
  }
}