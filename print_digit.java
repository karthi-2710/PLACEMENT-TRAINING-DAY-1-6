public class print_digit {
    public static void main(String[] args) {
       int num=7870;
           
        for(int i=num;i!=0; i=i/10){
            System.out.println(i%10);
            
        }
    }
}
