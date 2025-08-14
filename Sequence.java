
import java.util.Scanner;


public class Sequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element :");
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1 ; i<=n ; ++i){
            sum = sum+i;
            System.out.println(sum);
        }
        for(int j=n ; j>=1 ; j--){
            sum = sum - j;
            System.out.println(sum);
        }
    }
}
