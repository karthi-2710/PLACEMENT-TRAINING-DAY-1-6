public class three_pointer_approach_on_sorting {
    public static void main(String[] args) {
	    
	    int[] arr={0,0,0,0,2,1,2,1,0,1,2,0,1,1,1,2,2,0};
		  int n=arr.length;
        int i=0,k=0,j=n-1;
        while(k<=j){
            if(arr[k]==0){
                int temp=arr[i];
                arr[i]=arr[k];
                arr[k]=temp;
                i++;
                k++;
            }
            else if(arr[k]==2){
                int temp=arr[j];
                arr[j]=arr[k];
                arr[k]=temp;
                j--;
               
            }
            else{
                k++;
            }
        }
        
    for(int z=0;z<arr.length;z++)    
         System.out.print(arr[z]);     
        
	}
}
