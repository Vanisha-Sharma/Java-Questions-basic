
import java.util.Scanner;


public class Vowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the letter :");
            String letter=sc.next();

        for (int i = 0; i < letter.length(); i++) {
            char ch = letter.charAt(i);
            if (ch=='a' || ch=='A' || ch=='e' ||ch=='E' ||ch=='i' ||ch=='I' ||ch=='o' ||ch=='O' ||ch=='u' ||ch=='U'){
                System.out.println(ch + " is Vowel");
            }
            else{
                System.out.println(ch + " is Consonant");
            }
        }
    }
}