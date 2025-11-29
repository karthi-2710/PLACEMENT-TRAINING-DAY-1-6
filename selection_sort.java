public class selection_sort {
    public static void main(String[] args) {
	    
	 int[] arr={4,6,9,5,8,4,6};   
	    
    	for(int i=0;i<arr.length-1;i++){
            
            int min=i;
            
            for(int j=i+1;j<arr.length;j++){
                if(arr[min] >arr[j]){
                    min=j;
                }
            }
                int temp=arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
                
        }
        
        for(int i:arr){
            System.out.print(i+" ");
        }
        
        
        
	}
}
