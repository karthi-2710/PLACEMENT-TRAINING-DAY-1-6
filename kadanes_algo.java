public class kadanes_algo {
    	public static void main(String[] args) {
	int[] arr={1,2,3,-4,4,9,-3,2,0,-6,3,7};
	   int currsum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            currsum+=arr[i];
            if(currsum>maxsum){
                maxsum=currsum;
            }
            if(currsum<0){
                currsum=0;
            }
            
        }
        
        System.out.println(maxsum);
	}
}
