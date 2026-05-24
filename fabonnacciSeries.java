
import java.util.Scanner;

class fabonnacciSeries{
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter Your number");
      int n=sc.nextInt();
      int a=0;
      int b=1;
      System.out.println(a+""+b);
      for(int i=2;i<n;i++){
        int c=a+b;
        System.out.println("this is a fabinnacci Series"+c);
        a=b;
        b=c;
      }
  }
  
}