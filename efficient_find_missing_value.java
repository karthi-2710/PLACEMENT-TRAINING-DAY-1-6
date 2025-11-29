public class efficient_find_missing_value {
    public static void main(String[] args) {
		int[] arr={1,3,2,5,4,7};
	    int n=arr.length+1;
	    long exs=(n*(n+1))/2;
	    long rsum=0;
	    for(int i=0;i<n-1;i++){
	        rsum +=(long)arr[i];
	    }
	    
	    System.out.print(exs-rsum);
	    
	}
}
