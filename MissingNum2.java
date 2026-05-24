class MissingNum2{
  public static void main(String[] args) {
      int arr[]={1,2,3,4,6};
      int n=6;
      int totalSum=n*(n+1)/2;
      int sumarr=0;
      for (int i = 0; i <arr.length; i++) {
          sumarr=sumarr+arr[i];
      }
      int MissingNumber=totalSum-sumarr;
      System.out.println("Missing number"+MissingNumber);
  }
}