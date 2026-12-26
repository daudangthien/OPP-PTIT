/*
Input:

=== SINHVIEN.in
2
B19DCCN999
Ngo Quang Huy
0976544443
B19DCCN999@stu.ptit.edu.vn
B19DCCN997
Nguyen Manh Cuong
0987654321
B19DCCN997@stu.ptit.edu.vn

=== DETAI.in
3
Nguyen Hoai Nam
Xay dung website tim kiem nha thong minh
Tran Thanh Cong
Xay dung he thong diem danh bang nhan dang van tay
Le Thi My Uyen
Xay dung website cap nhat tin tuc

=== NHIEMVU.in
2
B19DCCN997 DT001
B19DCCN999 DT002

Output:
B19DCCN999 Ngo Quang Huy 0976544443 B19DCCN999@stu.ptit.edu.vn Tran Thanh Cong Xay dung he thong diem danh bang nhan dang van tay
B19DCCN997 Nguyen Manh Cuong 0987654321 B19DCCN997@stu.ptit.edu.vn Nguyen Hoai Nam Xay dung website tim kiem nha thong minh
*/

import java.util.*;
import java.io.*;

class SinhVien {
    String ma, ten, sdt, email;

    public SinhVien(String ma, String ten, String sdt, String email) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.email = email;
    }
}

class DeTai {
    String ma, giangVien, ten;

    public DeTai(int id, String giangVien, String ten) {
        this.ma = String.format("DT%03d", id);
        this.giangVien = giangVien;
        this.ten = ten;
    }
}

class NhiemVu implements Comparable<NhiemVu> {
    SinhVien sv;
    DeTai dt;

    public NhiemVu(SinhVien sv, DeTai dt) {
        this.sv = sv;
        this.dt = dt;
    }

    @Override
    public int compareTo(NhiemVu o) {
        // Tên đề tài tăng dần
        if (!this.dt.ten.equals(o.dt.ten)) {
            return this.dt.ten.compareTo(o.dt.ten);
        }

        // Nếu trùng tên đề tài thì mã sinh viên tăng dần
        return this.sv.ma.compareTo(o.sv.ma);
    }

    @Override
    public String toString() {
        return sv.ma + " " + sv.ten + " " + sv.sdt + " "
                + sv.email + " " + dt.giangVien + " " + dt.ten;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("DETAI.in"));
        Scanner sc3 = new Scanner(new File("NHIEMVU.in"));

        HashMap<String, SinhVien> dsSV = new HashMap<>();
        HashMap<String, DeTai> dsDT = new HashMap<>();
        ArrayList<NhiemVu> ds = new ArrayList<>();

        // Đọc file SINHVIEN.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            String sdt = sc1.nextLine();
            String email = sc1.nextLine();

            SinhVien sv = new SinhVien(ma, ten, sdt, email);
            dsSV.put(ma, sv);
        }

        // Đọc file DETAI.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 1; i <= m; i++) {
            String giangVien = sc2.nextLine();
            String ten = sc2.nextLine();

            DeTai dt = new DeTai(i, giangVien, ten);
            dsDT.put(dt.ma, dt);
        }

        // Đọc file NHIEMVU.in
        int k = sc3.nextInt();

        for (int i = 0; i < k; i++) {
            String maSV = sc3.next();
            String maDT = sc3.next();

            // Tìm sinh viên và đề tài tương ứng
            SinhVien sv = dsSV.get(maSV);
            DeTai dt = dsDT.get(maDT);

            // Ghép sinh viên với đề tài
            ds.add(new NhiemVu(sv, dt));
        }

        // Sắp xếp danh sách
        Collections.sort(ds);

        // In kết quả
        for (NhiemVu x : ds) {
            System.out.println(x);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}