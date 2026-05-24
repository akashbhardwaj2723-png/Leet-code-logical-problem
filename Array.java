// this matrix given a single matrix print squre matrix;

public  class Array{
  public static void main(String[] args) {
      int n=3;
      int m=3;
      int arr[]={2,3,4,5,6,7,8,3,6};
      for (int i = 0; i < n; i++) {
          for (int j = 0; j < m; j++) {
             System.out.print(arr[i]+" "); 
          }
          System.out.println( );
      }
  }
}