public class find_sec_max {
    public static void main(String[] args) {
		int[] arr={300,68,300,4,5,10,3,9};
		int max=arr[0];
		int smax=-1;
		for(int i=1;i<arr.length;i++){
		    if(arr[i]>max){
		        smax=max;
		        max=arr[i];
		        
		    }else if(arr[i]>smax && arr[i]!=max){
		        smax=arr[i];
		    }
		}
		
		System.out.print(smax);
	}
}
