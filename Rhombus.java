
import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of row and column : ");
        int row = sc.nextInt();
        int column = sc.nextInt();

        for (int i=1; i<=row; i++){
            for (int j=i; j<=column; j++){
                System.out.print(" ");
            }
            for ( int k=1; k<=column; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
