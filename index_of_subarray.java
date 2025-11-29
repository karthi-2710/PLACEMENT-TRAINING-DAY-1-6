public class index_of_subarray {
    public static void sub(int[] arr ,int t){
        
	for(int i=0;i<arr.length;i++){
	    for(int j=i;j<arr.length;j++){
	        int sum=0;
	        for(int k=i;k<=j;k++){
	             sum+=arr[k];
	        }
	        if(sum==t){
	            System.out.println(i+" "+ j);
	        }
	        
	    }
	}
    }
	public static void main(String[] args) {
	int[] arr={1 ,2, 3, 7, 5};
     sub(arr,12);
	}
}
