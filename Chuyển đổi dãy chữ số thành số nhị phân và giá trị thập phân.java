/*
Input (DATA.in):
2
5678321010286421
999999900000000000000000

Output:
10101 21
00000000000000000 0
*/

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt();

        while (n-- > 0) {
            String s = sc.next();
            StringBuilder sb = new StringBuilder();

            // Tách các chữ số 0 và 1
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);

                if (c == '0' || c == '1') {
                    sb.append(c);
                }
            }

            // Chuyển từ nhị phân sang thập phân
            long x = Long.parseLong(sb.toString(), 2);

            System.out.println(sb + " " + x);
        }
        sc.close();
    }
}