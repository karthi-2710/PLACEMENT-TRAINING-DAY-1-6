public class clockwise_rotate_array_by_one {
    public static void main(String[] args) {
	int[] arr={2,3,4,5,6};
	int l=arr.length;
	int temp=arr[l-1];
	for(int i=l-1;i>0;i--){
	    arr[i]=arr[i-1];
	}
	arr[0]=temp;
	
	for(int i=0;i<l;i++){
	    System.out.print(arr[i]+" ");
	}
	}
}
