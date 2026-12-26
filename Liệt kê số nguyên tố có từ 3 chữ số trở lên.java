/*
Input (DAYSO.DAT):
10
113 4 163 229 887 113 907 7 100 1000

Output:
113
163
229
887
907
*/

import java.util.*;
import java.io.*;

public class Main {
    // Kiểm tra số nguyên tố
    public static boolean nt(int n) {
        if (n < 2) return false;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DAYSO.DAT"));
        int n = sc.nextInt();

        TreeSet<Integer> set = new TreeSet<>();

        while (n-- > 0) {
            int x = sc.nextInt();

            // Số nguyên tố có từ 3 chữ số trở lên
            if (x >= 100 && nt(x)) {
                set.add(x);
            }
        }

        // In các số khác nhau theo thứ tự tăng dần
        for (int x : set) {
            System.out.println(x);
        }

        sc.close();
    }
}