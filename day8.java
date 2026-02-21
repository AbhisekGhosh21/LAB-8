import java.util.Scanner;

public class day8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String changedCase = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isUpperCase(ch))
                changedCase += Character.toLowerCase(ch);
            else
                changedCase += Character.toUpperCase(ch);
        }
        System.out.println("The string after changing the case is " + changedCase);

        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.println("The string after reversing is " + rev);

        String rev2 = new StringBuilder(str).reverse().toString();
        System.out.println("The string after reversing using function is " + rev2);

        String str2 = sc.nextLine();
        int diff = str.compareTo(str2);
        System.out.println("The difference between ASCII value is " + diff);

        String insert = sc.nextLine();
        String result = str + " " + insert;
        System.out.println("The string after insertion is : " + result);

        String str3 = sc.nextLine();
        System.out.println("Uppercase: " + str3.toUpperCase());
        System.out.println("Lowercase: " + str3.toLowerCase());

        String str4 = sc.nextLine();
        char ch = sc.next().charAt(0);
        int pos = str4.indexOf(ch);
        if (pos != -1)
            System.out.println("Position of entered character: " + pos);
        else
            System.out.println("Entered character is not present");

        String pal = sc.next();
        String palRev = new StringBuilder(pal).reverse().toString();
        if (pal.equals(palRev))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not a palindrome");

        sc.nextLine();
        String sentence = sc.nextLine();
        String[] words = sentence.trim().split("\\s+");
        int wordCount = words.length;

        int vowels = 0, consonants = 0;
        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("No. of words: " + wordCount);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);
    }
}