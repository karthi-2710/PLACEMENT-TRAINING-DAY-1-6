public class int_to_bin {
      public static void main(String[] args) {
  int[] arr=new int[32];
        int num=52;
        int j=0;
        int i;
        for(i=num; i!=0;i=i/2){
            arr[j++]=i%2;
            
        }
        
        
        for(i=j-1;i>=0;i--){
            System.out.print(arr[i]);
        }
        
    }
}
