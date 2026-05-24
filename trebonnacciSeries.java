
import java.util.Scanner;

class trebonnacciSeries{
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter your trefabonnacci number");
      int n=sc.nextInt();
      int a=0;
      int b=1;
      int c=1;
      // if(n>=1){System.out.println("a="+a);}
      //  if(n>=2){System.out.println("a="+b);}
      //   if(n>=3){System.out.println("a="+c);}
      System.out.println(a+" "+b+" "+c);
        for(int i=4;i<=n;i++){
          int d=a+b+c;
          System.out.println("This is a TreBonnaci Number"+d);
          a=b;
          b=c;
          c=d;
        }
  }
}