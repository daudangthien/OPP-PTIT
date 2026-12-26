/*
Input (DATA.in):
2
C THUONG 150 0.03
B VIP 200 0.05
2
Nguyen Van Hoang
55B1
01/01/2021
05/01/2021
Nguyen Trung Dung
04C6
01/01/2021
10/01/2021

Output:
KH02 Nguyen Trung Dung 04C6 9 1390.50
KH01 Nguyen Van Hoang 55B1 4 840.00
*/

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;
import java.math.RoundingMode;

class LoaiPhong {
    String ma, ten;
    BigDecimal donGia, phi;

    public LoaiPhong(String ma, String ten, String donGia, String phi) {
        this.ma = ma;
        this.ten = ten;
        this.donGia = new BigDecimal(donGia);
        this.phi = new BigDecimal(phi);
    }
}

class KhachHang implements Comparable<KhachHang> {
    String ma, ten, maPhong;
    LoaiPhong lp;
    LocalDate ngayDen, ngayDi;
    long soNgay;

    static DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public KhachHang(int id, String ten, String maPhong,
                     String ngayDen, String ngayDi, LoaiPhong lp) {
        this.ma = String.format("KH%02d", id);
        this.ten = ten;
        this.maPhong = maPhong;
        this.lp = lp;

        this.ngayDen = LocalDate.parse(ngayDen, fmt);
        this.ngayDi = LocalDate.parse(ngayDi, fmt);

        // Tính số ngày lưu trú thực tế
        this.soNgay = ChronoUnit.DAYS.between(this.ngayDen, this.ngayDi);
    }

    // Tính phần trăm giảm giá
    public int giamGia() {
        if (soNgay >= 30) return 6;
        if (soNgay >= 20) return 4;
        if (soNgay >= 10) return 2;
        return 0;
    }

    // Tính tiền phải trả
    public BigDecimal thanhTien() {
        // Nếu ở 0 ngày vẫn tính tiền 1 ngày
        long ngayTinhTien = Math.max(1, soNgay);

        // Tiền phòng = số ngày * đơn giá
        BigDecimal tien = lp.donGia.multiply(
                BigDecimal.valueOf(ngayTinhTien));

        // Cộng phí phục vụ
        tien = tien.multiply(BigDecimal.ONE.add(lp.phi));

        // Trừ phần trăm giảm giá
        tien = tien.multiply(BigDecimal.valueOf(100 - giamGia()))
                   .movePointLeft(2);

        // Làm tròn đến 2 chữ số thập phân
        return tien.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int compareTo(KhachHang o) {
        // Sắp xếp số ngày lưu trú giảm dần
        return Long.compare(o.soNgay, this.soNgay);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + maPhong + " "
                + soNgay + " " + thanhTien().toPlainString();
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));

        HashMap<String, LoaiPhong> mp = new HashMap<>();
        ArrayList<KhachHang> ds = new ArrayList<>();

        // Đọc danh sách loại phòng
        int m = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < m; i++) {
            String[] a = sc.nextLine().trim().split("\\s+");

            String ma = a[0];
            String ten = a[1];
            String donGia = a[2];
            String phi = a[3];

            LoaiPhong lp = new LoaiPhong(ma, ten, donGia, phi);
            mp.put(ma, lp);
        }

        // Đọc danh sách khách hàng
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {
            String ten = sc.nextLine();
            String maPhong = sc.nextLine();
            String ngayDen = sc.nextLine();
            String ngayDi = sc.nextLine();

            // Lấy ký tự thứ 3 của mã phòng
            String maLP = maPhong.substring(2, 3);

            // Tìm loại phòng tương ứng
            LoaiPhong lp = mp.get(maLP);

            ds.add(new KhachHang(i, ten, maPhong,
                                ngayDen, ngayDi, lp));
        }

        // Sắp xếp danh sách
        Collections.sort(ds);

        // In kết quả
        for (KhachHang x : ds) {
            System.out.println(x);
        }

        sc.close();
    }
}