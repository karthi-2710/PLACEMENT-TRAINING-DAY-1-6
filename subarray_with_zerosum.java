import java.util.HashSet;

public class subarray_with_zerosum {
    static boolean findsum(int arr[]) {
        // Your code here
        HashSet <Integer > tab=new HashSet<>();
        int[] prifixsum=new int[arr.length];
        prifixsum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prifixsum[i]=arr[i]+prifixsum[i-1];
        }
        for(int j=0;j<arr.length;j++){
            if(tab.contains(prifixsum[j]) || prifixsum[j]==0){
                return true;
            }
            else {
                tab.add(prifixsum[j]);
            }
        }
        return false;
    }
}
