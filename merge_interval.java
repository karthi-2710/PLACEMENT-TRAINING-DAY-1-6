import java.util.ArrayList;
import java.util.Arrays;

public class merge_interval {
     public ArrayList<int[]> mergeOverlap(int[][] arr) {
        // Code here
        ArrayList<int[]> res=new ArrayList<>();
        Arrays.sort(arr,(a,b) -> a[0]-b[0]);
        
        int[] temp=new int[2];
        temp[0]=arr[0][0];
        temp[1]=arr[0][1];
        for(int i=1;i<arr.length;i++){
            
                if(arr[i][0]<=temp[1]){
                    temp[1]=Math.max(temp[1], arr[i][1]);
                    
                }else{
                    res.add(temp);
                    temp=arr[i];
                }
            
        }
        res.add(temp);
        
        return res;
    }
}
