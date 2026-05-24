
import java.util.Scanner;

class fourPeroneFree{
 public static void main(String[] args) {
  Scanner sc =new Scanner(System.in);
  System.out.println("Enter Your Botal you can drink");
  int bottles=sc.nextInt();
    //  int bottles=15;
     int exchange=4;
      
      int total=bottles;
      int empty=bottles;
      while(empty >= exchange){
        int free =empty / exchange;
        total+=free;
        //tatal=total+free
        empty=free+(empty % exchange);
      }
      System.out.println("Total botales you can drink"+total);
 }
}