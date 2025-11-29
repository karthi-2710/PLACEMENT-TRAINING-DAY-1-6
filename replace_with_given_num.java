public class replace_with_given_num {
     public static void main(String[] args) {
       int num=52272;
        int res=0;
        int mul=1;
        
        while(num!=0){
            
            int ld = num%10;
            if(ld==2){
                ld=6;
            }
            res = res+ld* mul;
            mul=mul*10;
            num=num/10;    
        }
        
        System.out.println(res);
        
    }
}
