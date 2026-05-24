public  class SqureMtx{
  public static void main(String[] args) {
      int n=3;
      int m=3;
      int arr[][]={{2,3,4},{4,5,6},{3,1,2}};
      int sum=0;
      for (int i = 0; i < n; i++) {
          for (int j = 0; j < m; j++) {
              sum+=arr[i][j];
               System.out.print(arr[i][j]+" ");
          }
         System.out.println( );
      }
      System.out.println("this matrix squre mtx sum of all number:"+sum);
  }
}