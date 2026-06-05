import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int flag = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                flag |= (1 << (ch - 'A'));
            }
        }

        if (flag == ((1 << 26) - 1)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
