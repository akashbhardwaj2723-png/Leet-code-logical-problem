

// given array [1,2,3,4,5,6,7,8,9] target=10; then retun arr index [3,5]
public  class TargetnumAndIndexret{
  public static void main(String[] args) {
       int arr[]={2,3,4,5,6,7,8};
       int target=9;
        int i=0;
        int j=arr.length-1;
        while(i<j){
     
            int sum=arr[i]+arr[j];
              if(sum==target){
                System.out.println("Index:"+i+","+j);
                 break;
              }
              else if (sum<target) {
                  i++;
              }
              else{
                j--;
              }
                             
          }
           
  }
}
