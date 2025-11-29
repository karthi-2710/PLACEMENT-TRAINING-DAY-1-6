public class subarray {
    public static void main(String[] args) {
	int[] arr={1,2,3,4,4,9,3,2,0,6,3,7};
	for(int i=0;i<arr.length;i++){
	    for(int j=i;j<arr.length;j++){
	        for(int k=i;k<=j;k++){
	            System.out.print(arr[k]);
	        }
	        System.out.println();
	    }
	}
	}
}
