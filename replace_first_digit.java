public class replace_first_digit {
    public static void main(String[] args) {
      int num=7893;
        
        int len=(int)Math.log10(num);
        int ans=6*(int)(Math.pow(10,len))+(int)(num%(Math.pow(10,len)));
        
        System.out.print(ans);
    }
}
