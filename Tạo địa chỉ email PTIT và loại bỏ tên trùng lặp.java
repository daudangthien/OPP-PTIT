/*
Input (DANHSACH.in):
  nGUYEn    quaNG   vInH
tRan  thi THU   huOnG
  nGO   quoC  VINH
lE       tuAn   aNH
NGO QUOC VINH
Tran THI THU huong

Output:
vinhnq@ptit.edu.vn
huongttt@ptit.edu.vn
vinhnq2@ptit.edu.vn
anhlt@ptit.edu.vn
*/

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DANHSACH.in"));

        HashSet<String> set = new HashSet<>();
        HashMap<String, Integer> mp = new HashMap<>();

        // Đọc đến hết file
        while (sc.hasNextLine()) {
            // Chuẩn hóa họ tên
            String s = sc.nextLine().trim().toLowerCase()
                         .replaceAll("\\s+", " ");

            // Nếu họ tên đã xuất hiện thì bỏ qua
            if (set.contains(s)) continue;
            set.add(s);

            // Tách các từ trong họ tên
            String[] a = s.split(" ");

            // Lấy tên là từ cuối cùng
            String email = a[a.length - 1];

            // Ghép chữ cái đầu của họ và tên đệm
            for (int i = 0; i < a.length - 1; i++) {
                email += a[i].charAt(0);
            }

            // Đếm số lần xuất hiện của email
            mp.put(email, mp.getOrDefault(email, 0) + 1);

            // Nếu trùng email thì thêm số thứ tự
            if (mp.get(email) > 1) {
                email += mp.get(email);
            }

            System.out.println(email + "@ptit.edu.vn");
        }

        sc.close();
    }
}