
import java.util.Scanner;

public class Triangles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side1 of the triangle :");
        double side1 = sc.nextDouble();
        System.out.println("Enter the side2 of the triangle :");
        double side2 = sc.nextDouble();
        System.out.println("Enter the side3 of the triangle :");
        double side3 = sc.nextDouble();

        if (side1 == side2 && side2 == side3){
            System.out.println("It's Equilateral Triangle");
        }
            else if (side1 == side2 || side2 == side3 || side1 == side3){
                System.out.println("It's Isosceles Triangle");
            }
            else {
                System.out.println("It's Scalene Triangle");
            }
            
    }
}
