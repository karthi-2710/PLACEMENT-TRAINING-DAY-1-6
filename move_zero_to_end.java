public class move_zero_to_end {
    	public static void main(String[] args) {
	    int[] arr={1, 2, 0, 4, 3, 0, 5, 0};
		int l=arr.length;
        int i=0;
        while( i<l && arr[i]!=0){
            i++;
        }
        int j=i+1;
        for(;j<l;j++){
            if(arr[j]!=0){
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                i++;
            }
        }
        
        for(int z: arr)
           System.out.print(z+" ");
       
	}
}
