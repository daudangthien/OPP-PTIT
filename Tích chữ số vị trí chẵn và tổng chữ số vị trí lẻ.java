/*
Input:
3
12345678
20000
22334455667788

Output:
105 20
2 0
40320 35
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String n = sc.next();
            long tich = 1;
            int tong = 0;

            for (int i = 0; i < n.length(); i++) {
                int x = n.charAt(i) - '0'; // Chuyển ký tự thành số

                if (i % 2 == 0) { // Vị trí chẵn
                    if (x != 0) {
                        tich *= x;
                    }
                } else { // Vị trí lẻ
                    tong += x;
                }
            }

            System.out.println(tich + " " + tong);
        }
    }
}