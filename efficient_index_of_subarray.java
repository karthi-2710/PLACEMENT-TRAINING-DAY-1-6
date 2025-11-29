import java.util.ArrayList;

public class efficient_index_of_subarray {
    class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        ArrayList<Integer> res=new ArrayList<>();
    int n=arr.length;
    int i=0,j=0,sum=0;
    while(i!=arr.length && j<=arr.length){
        if(sum==target){
            res.add(i+1);
            res.add(j);
            break;
        }else if(sum<target && j<arr.length){
            sum+=arr[j];
            j++;
        }else{
            sum-=arr[i];
            i++;
        }
    }
    if(res.size()!=2){
        res.add(-1);
        return res;
    }
    
     return res;   
        }
        
    }
}
