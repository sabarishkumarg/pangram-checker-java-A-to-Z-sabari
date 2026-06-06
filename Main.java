import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        long lower = 0;
        long upper = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                lower |= (1L << (ch - 'a'));
            }
            else if (ch >= 'A' && ch <= 'Z') {
                upper |= (1L << (ch - 'A'));
            }
        }

        long allLetters = (1L << 26) - 1;

        if (lower == allLetters && upper == allLetters) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
