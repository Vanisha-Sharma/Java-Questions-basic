import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter Five mumbers :");
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
		int max,min,Smax=0,Smin;

            if ( a>=b ){
                max = a;
                Smax = b;
            }
            else {
                max = b;
                Smax = a;
            }

            if (c>=max){
                Smax = max;
                max = c;
            }
            else if(c>=Smax){
                Smax = c;
            }

            if (d>=max){
                Smax = max;
                max = d;
            }
            else if (d>=Smax){
                Smax = d;
            }

            if (e>=max){
                Smax = max;
                max = e;
            }
            else if (e>=Smax){
                Smax = e;
            }


            if (a<=b){
                min = a;
                Smin = b;
            }
            else {
                min = b;
                Smin = a;
            }

            if (c<=min){
                Smin = min;
                min = c;
            }
            else if (c<=Smin){
                Smin = c;
            }


            if (d<=min){
                Smin = min;
                min = d;
            }
            else if (d<=Smin){
                Smin = d;
            }


            if (e<=min){
                Smin = min;
                min = e;
            }
            else if (e<=Smin){
                Smin = e;
            }
            
        System.out.println("Maximum is :"+max);
        System.out.println("Second Maximum is :"+Smax);
        System.out.println("Minimum is :"+min);
        System.out.println("Second Minimum is :"+Smin);
    sc.close();
	
    }
}
