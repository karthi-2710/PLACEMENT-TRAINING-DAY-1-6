import java.util.ArrayList;

public class sum_2_num_in_array_get_tar {
    public static void main(String[] args) {
	int[] arr={2,7,11,15};
	int len=arr.length;
	int t=9;
    ArrayList<Integer> res=new ArrayList<>();
        int i=0,j=arr.length-1;
        while(i<j){
            int sum=arr[i]+arr[j];
            if(sum==t){
                res.add(i+1);
                res.add(j+1);
                 break;
            }else if(sum<t){
                i++;
            }else{
                j--;
            }
        }
        if(i==j){
        res.add(-1);
        res.add(-1);
        }
        
        System.out.print(res);
        
	}
}
