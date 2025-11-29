public class count_zero {
    
    public static void main(String[] args) {
    int[] arr={1,1,1,0,0,0,0,0,0,0};
    int i=0,j=arr.length-1;
    while(i<=j){
        int mid=(i+j)/2;
        if(arr[mid]==1){
            i=mid+1;
        }else{
            j=mid-1;
        }
    }
    System.out.println(arr.length-(j+1));
    }
}
