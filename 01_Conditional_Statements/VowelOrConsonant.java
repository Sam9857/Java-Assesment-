import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = Character.toLowerCase(sc.next().charAt(0));
        if (!Character.isLetter(ch)) System.out.println("Not an alphabet character");
        else if ("aeiou".indexOf(ch) != -1) System.out.println(ch + " is a Vowel");
        else System.out.println(ch + " is a Consonant");
        sc.close();
    }
}
