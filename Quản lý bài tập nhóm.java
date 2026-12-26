/*
Input:

=== SINHVIEN.in
5
B17DTCN001
Nguyen Chi  Linh
0987345543
B17DTCN011
Vu Viet Thang
0981234567
B17DTCN023
Pham Trong Thang
0992123456
B17DTCN022
Nguyen Van  Quyet
0977865432
B17DTCN031
Ngo Thanh Vien
0912313111

=== BAITAP.in
2
Xay dung website ban dien thoai truc tuyen
Xay dung ung dung quan ly benh nhan Covid-19

=== NHOM.in
B17DTCN001 1
B17DTCN011 1
B17DTCN023 1
B17DTCN022 2
B17DTCN031 2

Output:
B17DTCN001 Nguyen Chi  Linh 0987345543 1 Xay dung website ban dien thoai truc tuyen
B17DTCN011 Vu Viet Thang 0981234567 1 Xay dung website ban dien thoai truc tuyen
B17DTCN022 Nguyen Van  Quyet 0977865432 2 Xay dung ung dung quan ly benh nhan Covid-19
B17DTCN023 Pham Trong Thang 0992123456 1 Xay dung website ban dien thoai truc tuyen
B17DTCN031 Ngo Thanh Vien 0912313111 2 Xay dung ung dung quan ly benh nhan Covid-19
*/

import java.util.*;
import java.io.*;

class SinhVien {
    String ma, ten, sdt;

    public SinhVien(String ma, String ten, String sdt) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
    }
}

class BaiTap {
    int stt;
    String ten;

    public BaiTap(int stt, String ten) {
        this.stt = stt;
        this.ten = ten;
    }
}

class Nhom implements Comparable<Nhom> {
    SinhVien sv;
    BaiTap bt;

    public Nhom(SinhVien sv, BaiTap bt) {
        this.sv = sv;
        this.bt = bt;
    }

    // Sắp xếp theo mã sinh viên tăng dần
    @Override
    public int compareTo(Nhom o) {
        return this.sv.ma.compareTo(o.sv.ma);
    }

    @Override
    public String toString() {
        return sv.ma + " " + sv.ten + " " + sv.sdt
                + " " + bt.stt + " " + bt.ten;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("BAITAP.in"));
        Scanner sc3 = new Scanner(new File("NHOM.in"));

        HashMap<String, SinhVien> dsSV = new HashMap<>();
        HashMap<Integer, BaiTap> dsBT = new HashMap<>();
        ArrayList<Nhom> ds = new ArrayList<>();

        // Đọc file SINHVIEN.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            String sdt = sc1.nextLine();

            SinhVien sv = new SinhVien(ma, ten, sdt);
            dsSV.put(ma, sv);
        }

        // Đọc file BAITAP.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 1; i <= m; i++) {
            String ten = sc2.nextLine();

            BaiTap bt = new BaiTap(i, ten);
            dsBT.put(i, bt);
        }

        // Đọc file NHOM.in
        // File này không có dòng ghi số lượng
        for (int i = 0; i < n; i++) {
            String maSV = sc3.next();
            int stt = sc3.nextInt();

            // Tìm sinh viên và bài tập tương ứng
            SinhVien sv = dsSV.get(maSV);
            BaiTap bt = dsBT.get(stt);

            ds.add(new Nhom(sv, bt));
        }

        // Sắp xếp theo mã sinh viên tăng dần
        Collections.sort(ds);

        // In kết quả
        for (Nhom x : ds) {
            System.out.println(x);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}