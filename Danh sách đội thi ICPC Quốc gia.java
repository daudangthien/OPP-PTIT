/*
Input:

=== INSTITUTION.in
2
PSA People's Security Academy
NEU National Economics University

=== REGISTER.in
2
PSA 2
PSA_G63
PSA_HTK
NEU 2
NEU_ONE
NEU_TWO

Output:
team01 NEU_ONE National Economics University
team02 NEU_TWO National Economics University
team03 PSA_G63 People's Security Academy
team04 PSA_HTK People's Security Academy
*/

import java.util.*;
import java.io.*;

class Truong {
    String ma, ten;

    public Truong(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class Team implements Comparable<Team> {
    String ma, ten;
    Truong truong;

    public Team(String ten, Truong truong) {
        this.ten = ten;
        this.truong = truong;
    }

    @Override
    public int compareTo(Team o) {
        // Tên đầy đủ của trường tăng dần
        if (!this.truong.ten.equals(o.truong.ten)) {
            return this.truong.ten.compareTo(o.truong.ten);
        }

        // Nếu cùng tên trường thì tên đội tăng dần
        return this.ten.compareTo(o.ten);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + truong.ten;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("INSTITUTION.in"));
        Scanner sc2 = new Scanner(new File("REGISTER.in"));

        HashMap<String, Truong> mp = new HashMap<>();
        ArrayList<Team> ds = new ArrayList<>();

        // Đọc file INSTITUTION.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            // Tách mã trường và tên đầy đủ
            String[] a = sc1.nextLine().split(" ", 2);

            String ma = a[0];
            String ten = a[1];

            Truong t = new Truong(ma, ten);
            mp.put(ma, t);
        }

        // Đọc file REGISTER.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 0; i < m; i++) {
            String[] a = sc2.nextLine().split("\\s+");

            String maTruong = a[0];
            int soDoi = Integer.parseInt(a[1]);

            // Tìm trường theo mã viết tắt
            Truong t = mp.get(maTruong);

            // Đọc danh sách đội thi của trường
            for (int j = 0; j < soDoi; j++) {
                String tenDoi = sc2.nextLine();

                ds.add(new Team(tenDoi, t));
            }
        }

        // Sắp xếp theo tên trường rồi tên đội
        Collections.sort(ds);

        // Sinh mã đội SAU KHI sắp xếp
        for (int i = 0; i < ds.size(); i++) {
            ds.get(i).ma = String.format("team%02d", i + 1);

            System.out.println(ds.get(i));
        }

        sc1.close();
        sc2.close();
    }
}