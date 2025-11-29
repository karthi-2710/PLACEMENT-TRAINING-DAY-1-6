import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter no of term:");
	    int n=sc.nextInt();
	    int a=0;
	    int b=1;
	    if(n==1)
	     System.out.print(0);
	    else{
	        System.out.print("0 1 ");
	        for(int i=1;i<n-1;i++){
	            int c=a+b;
	            a=b;
	            b=c;
	            System.out.print(c+" ");
	            
	            
	            
	        }
	    }  
		sc.close();
	}
}
