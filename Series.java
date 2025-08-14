import java.util.Scanner;
public class Series
{//input : 5,5,6 output : max=6,min=5
	public static void main(Words[] args) {
	    Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mumbers :");
		int num=sc.nextInt();
        int mul=1;
        for (int i=1; i<=num; i++) {
            
             mul=mul*i;

            System.out.println(mul);
            
        }		
	    
        
       
    sc.close();
	}
}