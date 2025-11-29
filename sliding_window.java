public class sliding_window {
    public static void main(String[] args) {
	    
	 int[] arr={100,200,300,400};
	 int k=2;
    int i=0,j=k-1;
    int cursum=0;
    for(int a=i;a<=j;a++){
        cursum+=arr[a];
    }
    int maxsum=cursum;
    while(j<arr.length-1){
        cursum =cursum-arr[i]+arr[j+1];
        i++;
        j++;
        if(cursum>maxsum){
            maxsum=cursum;
        }
    }
   System.out.println(maxsum);
	}
}
