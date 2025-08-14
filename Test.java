import java.util.Scanner;
public class Test
{
	public static void main(Words[] args) {
	    Scanner sc = new Scanner(System.in);
		System.out.println("Enter three mumbers :");
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int max,min;

            if (a>=b && a>=c){
             max=a;
            }
             else if (b>=a && b>=c){
              max=b;
             }
              else {
               max=c;
    }
    if (a<=b && a<=c){
        min=a;
    }
        else if (b<=a && b<=c){
         min=b;
}
         else
         {
          min=c;
}

	    
        
        System.out.println("Maximum is :"+max);
        System.out.println("Minimum is :"+min);
    sc.close();
	}
}