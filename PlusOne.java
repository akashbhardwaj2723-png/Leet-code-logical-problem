//this code given array[2,3,4,5]; ek number hai k=23;arry+number;2345+23=2368; add number or array return array[8,6,3,2]
class PlusOne{
  public  static int[] plusone(int[] digit){
    int n=digit.length;
    for (int i = n-1; i >=0; i--) {
        if(digit[i]<9){
          digit[i]++;
          return digit;
        }
        digit[i]=0;
    }
  int[] result=new int [n+1];
  result[0]=1;
  return  result;
  }
  public static void main(String[] args) {
      int []digit={9,9};
      int []ans=plusone(digit);
      for (int i = 0; i < ans.length; i++) {
          System.out.print(ans[i]+"");
      }
  }
}