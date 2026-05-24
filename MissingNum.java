class MissingNum{
  public static void main(String[] args) {
      int []arr={1,2,4,6,7,8};
      int min=arr[0];
      int max=arr[arr.length-1];
      for (int i = min;i<=max;  i++) {
          boolean fonud=false;
          for (int j= 0; j< arr.length; j++) {
              if(arr[j]==i){
                fonud=true;
                break;
              }
          }
          if(!fonud){
            System.out.println("Missing number :"+i);
          }
      }
  }
}