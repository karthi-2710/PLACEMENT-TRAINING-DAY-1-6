public class anticlock_rotate_array_by_one {
    public static void main(String[] args) {
	int[] arr={2,3,4,5,6};
	int l=arr.length;
	int temp=arr[0];
	for(int i=0;i<l-1;i++){
	    arr[i]=arr[i+1];
	}
	arr[l-1]=temp;
	
	for(int i=0;i<l;i++){
	    System.out.print(arr[i]+" ");
	}
	}
}