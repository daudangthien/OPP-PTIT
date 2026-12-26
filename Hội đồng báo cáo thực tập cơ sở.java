/*
Input:

=== SINHVIEN.in
2
B19DCCN999
Ngo Quang Huy
0976544443
B19DCCN999@stu.ptit.edu.vn
B17DCCN997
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

=== HOIDONG.in
2
B17DCCN997 DT001 HD2
B19DCCN999 DT002 HD1

Output:
DANH SACH HOI DONG 1:
B19DCCN999 Ngo Quang Huy Xay dung he thong diem danh bang nhan dang van tay Tran Thanh Cong
DANH SACH HOI DONG 2:
B17DCCN997 Nguyen Manh Cuong Xay dung website tim kiem nha thong minh Nguyen Hoai Nam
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

class HoiDong implements Comparable<HoiDong> {
    SinhVien sv;
    DeTai dt;
    int stt;

    public HoiDong(SinhVien sv, DeTai dt, String maHD) {
        this.sv = sv;
        this.dt = dt;

        // Tách số thứ tự hội đồng: HD1 -> 1, HD2 -> 2
        this.stt = Integer.parseInt(maHD.substring(2));
    }

    @Override
    public int compareTo(HoiDong o) {
        // Sắp xếp theo số thứ tự hội đồng tăng dần
        if (this.stt != o.stt) {
            return this.stt - o.stt;
        }

        // Cùng hội đồng thì mã sinh viên tăng dần
        return this.sv.ma.compareTo(o.sv.ma);
    }

    @Override
    public String toString() {
        return sv.ma + " " + sv.ten + " "
                + dt.ten + " " + dt.giangVien;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("DETAI.in"));
        Scanner sc3 = new Scanner(new File("HOIDONG.in"));

        HashMap<String, SinhVien> dsSV = new HashMap<>();
        HashMap<String, DeTai> dsDT = new HashMap<>();
        ArrayList<HoiDong> ds = new ArrayList<>();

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

        // Đọc file HOIDONG.in
        int k = sc3.nextInt();

        for (int i = 0; i < k; i++) {
            String maSV = sc3.next();
            String maDT = sc3.next();
            String maHD = sc3.next();

            // Tìm sinh viên và đề tài
            SinhVien sv = dsSV.get(maSV);
            DeTai dt = dsDT.get(maDT);

            // Ghép sinh viên, đề tài và hội đồng
            ds.add(new HoiDong(sv, dt, maHD));
        }

        // Sắp xếp theo hội đồng, sau đó theo mã sinh viên
        Collections.sort(ds);

        // Lưu hội đồng hiện tại
        int current = 0;

        for (HoiDong x : ds) {
            // Khi chuyển sang hội đồng mới thì in tiêu đề
            if (x.stt != current) {
                current = x.stt;
                System.out.println("DANH SACH HOI DONG "
                        + current + ":");
            }

            System.out.println(x);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}