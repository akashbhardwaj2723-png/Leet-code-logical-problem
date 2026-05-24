public class MaxMinArray{
  public static void main(String[] args) {
    int arr[]={2,3,4,5,6,8,1,9,7};
    int max=0;
     int min=0;
      for (int i = 0; i <arr.length-1; i++) {
          if(arr[i]>max){
            max=arr[i];
           }
           else{
           min=arr[i];
           }
          
      }
      System.out.println(max);
      System.out.println(min);
  }
}