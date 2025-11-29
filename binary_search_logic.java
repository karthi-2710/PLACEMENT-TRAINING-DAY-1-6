public class binary_search_logic {
     public int binarysearch(int[] arr, int k) {
        // Code Here
        
      int low=0,high=arr.length-1;
      
      int target=k;
      
      while(low<=high){
      int mid=(low+high)/2;
      if(arr[mid]==target ){
          return mid;
          } 
     else if(arr[mid]<target){
 	        low=mid+1;
	       
	 }else if(arr[mid]>target){
	        high=mid-1;
	      
	           }
	   }
	   
	  
	   return -1;
	   
}
}
