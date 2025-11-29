import java.util.*;
public class logic_of_common_in_3_sortedarray{
  
    public List<Integer> commonElements(List<Integer> arr1, List<Integer> arr2, List<Integer> arr3) {
        int i=0,j=0,k=0;
        int ra = Integer.MIN_VALUE;
        List<Integer> res = new ArrayList<>();
        while(i<arr1.size() && j<arr2.size() && k<arr3.size()){
            if(arr1.get(i).equals(arr2.get(j)) && arr2.get(j).equals(arr3.get(k))){
                if(!arr2.get(j).equals(ra)){
                res.add(arr3.get(k));
                ra=arr3.get(k); 
                }
                i++;j++;k++;
            }else{
                int smallest = Math.min(arr1.get(i),Math.min(arr2.get(j),arr3.get(k)));
                if(smallest==arr1.get(i)){
                    i++;
                }else if(smallest==arr2.get(j)){
                    j++;
                }else{
                    k++;
                }
            }
        }
        if(res.size()==0){
            res.add(-1);
            return res;
        }
        return res;
    }
}

