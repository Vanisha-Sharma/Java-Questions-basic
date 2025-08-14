import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your PHYSICS marks :");
        float phy = sc.nextFloat();
        System.out.println("Enter your CHEMISTRY marks :");
        float chem = sc.nextFloat();
        System.out.println("Enter your MATHEMATICS marks :");
        float math = sc.nextFloat();
        System.out.println("Enter your BIOLOGY marks :");
        float bio = sc.nextFloat();
        System.out.println("Enter your COMPUTER marks :");
        float comp = sc.nextFloat();
        
        if (phy < 0 || phy >100 || chem < 0 || chem > 100 || math < 0 || math > 100 || bio < 0 || bio > 100 || comp < 0 || comp > 100){
            System.out.println("Marks should be between 0 to 100");
        }
        else {

        double total = 500;

        double percentage = 0;
        percentage = ((phy+chem+math+bio+comp)/total) * 100;
         System.out.println(percentage + "%");

        if (percentage >= 90){
            System.out.println("Grade A");
        }
            else if (percentage >= 80){
                System.out.println("Grade B");
            }
            else if (percentage >= 70){
                System.out.println("Grade C");
            }
            else if (percentage >= 60){
                System.out.println("Grade D");
            }
            else if (percentage >= 40){
                System.out.println("Grade E");
            }
        else {
            System.out.println("Grade F");
        }
    }
    }
}
