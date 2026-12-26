/*
Input:

=== MONHOC.in
2
INT1155 Tin hoc co so 2
INT1306 Cau truc du lieu va giai thuat

=== GIANGVIEN.in
2
GV01 Nguyen Van An
GV02 Hoang Binh Minh

=== GIOCHUAN.in
2
GV01 INT1155 113.2
GV02 INT1306 126.72

Output:
Nguyen Van An 113.20
Hoang Binh Minh 126.72
*/

import java.util.*;
import java.io.*;

class MonHoc {
    String ma, ten;

    public MonHoc(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }
}

class GiangVien {
    String ma, ten;
    double tongGio;

    public GiangVien(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
        this.tongGio = 0;
    }

    @Override
    public String toString() {
        return ten + " " + String.format(Locale.US, "%.2f", tongGio);
    }
}

class GioChuan {
    GiangVien gv;
    MonHoc mh;
    double gio;

    public GioChuan(GiangVien gv, MonHoc mh, double gio) {
        this.gv = gv;
        this.mh = mh;
        this.gio = gio;
    }

    public void tinhGio() {
        gv.tongGio += gio;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("GIANGVIEN.in"));
        Scanner sc3 = new Scanner(new File("GIOCHUAN.in"));

        HashMap<String, MonHoc> dsMH = new HashMap<>();
        LinkedHashMap<String, GiangVien> dsGV = new LinkedHashMap<>();

        // Đọc file MONHOC.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String[] a = sc1.nextLine().split(" ", 2);
            MonHoc mh = new MonHoc(a[0], a[1]);
            dsMH.put(mh.ma, mh);
        }

        // Đọc file GIANGVIEN.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 0; i < m; i++) {
            String[] a = sc2.nextLine().split(" ", 2);
            GiangVien gv = new GiangVien(a[0], a[1]);
            dsGV.put(gv.ma, gv);
        }

        // Đọc file GIOCHUAN.in
        int k = Integer.parseInt(sc3.nextLine());

        for (int i = 0; i < k; i++) {
            String[] a = sc3.nextLine().split("\\s+");

            GiangVien gv = dsGV.get(a[0]);
            MonHoc mh = dsMH.get(a[1]);
            double gio = Double.parseDouble(a[2]);

            GioChuan gc = new GioChuan(gv, mh, gio);
            gc.tinhGio();
        }

        // In danh sách giảng viên theo thứ tự nhập
        for (GiangVien gv : dsGV.values()) {
            System.out.println(gv);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}