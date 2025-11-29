public class maxprofit {
    	public static void main(String[] args) {
	int[] prices={7,1,5,3,6,4};
        int s=prices[0];
        int m=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<s){
                s=prices[i];
            }else if(prices[i]-s > m){
                m=prices[i]-s;
            }
        }

        System.out.println(m);
       

        
  
	}
}
