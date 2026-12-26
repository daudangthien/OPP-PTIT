/*
Input:

=== SINHVIEN.in
2
B15DCKT150
NGUYEN NGOC SON
D15CQKT02-B
sv3@stu.ptit.edu.vn
B15DCKT199
NguyeN   TrONg Tung
D15CQKT02-B
sv4@stu.ptit.edu.vn

=== MONHOC.in
2
INT1155
Tin hoc co so 2
2
SKD1103
Ky nang tao lap Van ban
1

=== BANGDIEM.in
2
B15DCKT150 INT1155 8.5
B15DCKT150 SKD1103 9
1
D15CQKT02-B

Output:
BANG DIEM lop D15CQKT02-B:
B15DCKT150 Nguyen Ngoc Son INT1155 Tin hoc co so 2 8.5
B15DCKT150 Nguyen Ngoc Son SKD1103 Ky nang tao lap Van ban 9
*/

import java.util.*;
import java.io.*;

class SinhVien {
    String ma, ten, lop, email;

    public SinhVien(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = chuanHoa(ten);
        this.lop = lop;
        this.email = email;
    }

    // Chuẩn hóa họ tên sinh viên
    public String chuanHoa(String s) {
        String[] a = s.trim().toLowerCase().split("\\s+");
        String res = "";

        for (String x : a) {
            res += Character.toUpperCase(x.charAt(0))
                    + x.substring(1) + " ";
        }

        return res.trim();
    }
}

class MonHoc {
    String ma, ten;
    int soTin;

    public MonHoc(String ma, String ten, int soTin) {
        this.ma = ma;
        this.ten = ten;
        this.soTin = soTin;
    }
}

class BangDiem implements Comparable<BangDiem> {
    SinhVien sv;
    MonHoc mh;
    String diem;

    public BangDiem(SinhVien sv, MonHoc mh, String diem) {
        this.sv = sv;
        this.mh = mh;
        this.diem = diem;
    }

    @Override
    public int compareTo(BangDiem o) {
        // Mã môn học tăng dần
        if (!this.mh.ma.equals(o.mh.ma)) {
            return this.mh.ma.compareTo(o.mh.ma);
        }

        // Nếu cùng mã môn thì mã sinh viên tăng dần
        return this.sv.ma.compareTo(o.sv.ma);
    }

    @Override
    public String toString() {
        return sv.ma + " " + sv.ten + " "
                + mh.ma + " " + mh.ten + " " + diem;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
        Scanner sc2 = new Scanner(new File("MONHOC.in"));
        Scanner sc3 = new Scanner(new File("BANGDIEM.in"));

        HashMap<String, SinhVien> dsSV = new HashMap<>();
        HashMap<String, MonHoc> dsMH = new HashMap<>();
        ArrayList<BangDiem> ds = new ArrayList<>();

        // Đọc file SINHVIEN.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            String lop = sc1.nextLine();
            String email = sc1.nextLine();

            SinhVien sv = new SinhVien(ma, ten, lop, email);
            dsSV.put(ma, sv);
        }

        // Đọc file MONHOC.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 0; i < m; i++) {
            String ma = sc2.nextLine();
            String ten = sc2.nextLine();
            int soTin = Integer.parseInt(sc2.nextLine());

            MonHoc mh = new MonHoc(ma, ten, soTin);
            dsMH.put(ma, mh);
        }

        // Đọc file BANGDIEM.in
        int k = sc3.nextInt();

        for (int i = 0; i < k; i++) {
            String maSV = sc3.next();
            String maMH = sc3.next();
            String diem = sc3.next();

            // Tìm sinh viên và môn học tương ứng
            SinhVien sv = dsSV.get(maSV);
            MonHoc mh = dsMH.get(maMH);

            ds.add(new BangDiem(sv, mh, diem));
        }

        // Sắp xếp theo mã môn rồi mã sinh viên
        Collections.sort(ds);

        // Đọc số lớp cần truy vấn
        int q = sc3.nextInt();

        while (q-- > 0) {
            String lop = sc3.next();

            // In tiêu đề
            System.out.println("BANG DIEM lop " + lop + ":");

            // Lọc sinh viên theo lớp
            for (BangDiem x : ds) {
                if (x.sv.lop.equals(lop)) {
                    System.out.println(x);
                }
            }
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}