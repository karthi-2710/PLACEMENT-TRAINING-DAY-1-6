public class find_missing_value {
    	public static void main(String[] args) {
	int[] arr={1,3,2,5,4,7};
	int n=arr.length+1;
	for(int i=1;i<=n;i++){
	    int f=0;
	    for(int j=0;j<n-1;j++){
	        if(i==arr[j]){
	            f=1;
	            break;
	        }
	    }
	    if(f==0){
	     System.out.print(i);
	     break;
	    }
	}
	}
}
