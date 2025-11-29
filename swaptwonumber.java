
public class swaptwonumber {
    public static void main(String[] args) {
   int num=7883;
   int len=(int)Math.log10(num);
        
        int ld=num%10;
        int fd=num/(int)(Math.pow(10,len));
        
        num=(num-ld)+fd; 
        int ans=ld*(int)(Math.pow(10,len))+(int)(num%(Math.pow(10,len)));
         
     
        System.out.println(ans);
        
        
    }
}
