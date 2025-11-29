public class rotate_clock_by_key {
     public static void reverse(int[] arr,int i,int j){
	while(i<j){
	    int temp=arr[i];
	    arr[i]=arr[j];
	    arr[j]=temp;
	    i++;
	    j--;
	}
         
     }
	public static void main(String[] args) {
	int[] arr={2,3,4,5,6};
	int l=arr.length;
	int k=6;
	 k=k%l;
	reverse(arr,l-k,l-1);
	reverse(arr,0,l-k-1);
	reverse(arr,0,l-1);

	
	for(int i=0;i<arr.length;i++){
	    System.out.print(arr[i]+" ");
	}
	}
}
