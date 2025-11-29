public class bin_to_dec {
    public static void main(String[] args) {
        int bin=111;
        int res=0;
        int j=1;
        for(int i=bin;i!=0;i=i/10){
              res +=(i%10)*j;
              j*=2;
         }
           System.out.print(res);
}
}
