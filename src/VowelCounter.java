import java.util.Locale;
import java.util.Scanner;

public class VowelCounter {
    int count = 0;
    int checkVowel(String text)
    {
        String lowerText = text.toLowerCase();
        for (int i = 0; i < text.length(); i++)
        {
            char CHR = lowerText.charAt(i);
            if (CHR == 'a' || CHR == 'e' || CHR == 'i' || CHR == 'o' || CHR == 'u')
            {
                count++;
            }


        }
        return count;
    }

    public static void main(String[] s) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a String to find no of vowels in it");
        String text = sc.nextLine();
        VowelCounter vwc = new VowelCounter();
        vwc.checkVowel(text);
        System.out.println("Total no of vowels in this are: "+vwc.count);
    }
}
