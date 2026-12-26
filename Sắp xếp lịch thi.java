/*
Input:

=== MONTHI.in
2
MUL1320
Nhap mon da phuong tien
Bai tap lon + Van dap truc tuyen
BAS1203
Giai tich 1
Thi viet + Van dap truc tuyen

=== CATHI.in
2
09/01/2022
15:30
70172
09/01/2022
10:00
70279

=== LICHTHI.in
2
C001 MUL1320 01 46
C002 BAS1203 04 72

Output:
09/01/2022 10:00 70279 Giai tich 1 04 72
09/01/2022 15:30 70172 Nhap mon da phuong tien 01 46
*/

import java.util.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class MonThi {
    String ma, ten, hinhThuc;

    public MonThi(String ma, String ten, String hinhThuc) {
        this.ma = ma;
        this.ten = ten;
        this.hinhThuc = hinhThuc;
    }
}

class CaThi {
    String ma, phong;
    LocalDateTime thoiGian;

    static DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public CaThi(int id, String ngay, String gio, String phong) {
        this.ma = String.format("C%03d", id);
        this.phong = phong;

        // Ghép ngày và giờ thành LocalDateTime
        this.thoiGian = LocalDateTime.parse(ngay + " " + gio, fmt);
    }
}

class LichThi implements Comparable<LichThi> {
    MonThi mt;
    CaThi ct;
    String nhom;
    int soSV;

    public LichThi(CaThi ct, MonThi mt, String nhom, int soSV) {
        this.ct = ct;
        this.mt = mt;
        this.nhom = nhom;
        this.soSV = soSV;
    }

    @Override
    public int compareTo(LichThi o) {
        // Sắp xếp theo ngày và giờ tăng dần
        if (!this.ct.thoiGian.equals(o.ct.thoiGian)) {
            return this.ct.thoiGian.compareTo(o.ct.thoiGian);
        }

        // Nếu cùng thời gian thì mã ca thi tăng dần
        // Nếu cùng mã ca thi thì trả về 0
        return this.ct.ma.compareTo(o.ct.ma);
    }

    @Override
    public String toString() {
        return ct.thoiGian.format(CaThi.fmt) + " "
                + ct.phong + " " + mt.ten + " "
                + nhom + " " + soSV;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("MONTHI.in"));
        Scanner sc2 = new Scanner(new File("CATHI.in"));
        Scanner sc3 = new Scanner(new File("LICHTHI.in"));

        HashMap<String, MonThi> dsMT = new HashMap<>();
        HashMap<String, CaThi> dsCT = new HashMap<>();
        ArrayList<LichThi> ds = new ArrayList<>();

        // Đọc file MONTHI.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            String hinhThuc = sc1.nextLine();

            MonThi mt = new MonThi(ma, ten, hinhThuc);
            dsMT.put(ma, mt);
        }

        // Đọc file CATHI.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 1; i <= m; i++) {
            String ngay = sc2.nextLine();
            String gio = sc2.nextLine();
            String phong = sc2.nextLine();

            CaThi ct = new CaThi(i, ngay, gio, phong);
            dsCT.put(ct.ma, ct);
        }

        // Đọc file LICHTHI.in
        int k = sc3.nextInt();

        for (int i = 0; i < k; i++) {
            String maCT = sc3.next();
            String maMT = sc3.next();
            String nhom = sc3.next();
            int soSV = sc3.nextInt();

            // Tìm ca thi và môn thi tương ứng
            CaThi ct = dsCT.get(maCT);
            MonThi mt = dsMT.get(maMT);

            // Ghép thành lịch thi
            ds.add(new LichThi(ct, mt, nhom, soSV));
        }

        // Sắp xếp danh sách lịch thi
        Collections.sort(ds);

        // In kết quả
        for (LichThi x : ds) {
            System.out.println(x);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}