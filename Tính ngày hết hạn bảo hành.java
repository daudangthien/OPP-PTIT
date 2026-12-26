/*
Input (MUAHANG.in):
2
KC740
May khoan KC1
39
18
KC742
May cat KC2
46
12
2
Le Ngoc Long
Hoang Mai
KC740
11
21/05/2009
Nguyen Sao Mai
Hoan Kiem
KC742
17
06/02/2009

Output:
KH02 Nguyen Sao Mai Hoan Kiem KC742 782 06/02/2010
KH01 Le Ngoc Long Hoang Mai KC740 429 21/11/2010
*/

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class SanPham {
    String ma, ten;
    long gia;
    int baoHanh;

    public SanPham(String ma, String ten, long gia, int baoHanh) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.baoHanh = baoHanh;
    }
}

class KhachHang implements Comparable<KhachHang> {
    String ma, ten, diaChi;
    SanPham sp;
    int soLuong;
    LocalDate ngayMua, ngayHetHan;

    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public KhachHang(int id, String ten, String diaChi, SanPham sp,
                     int soLuong, String ngayMua) {
        this.ma = String.format("KH%02d", id);
        this.ten = ten;
        this.diaChi = diaChi;
        this.sp = sp;
        this.soLuong = soLuong;

        // Chuyển chuỗi thành ngày
        this.ngayMua = LocalDate.parse(ngayMua, fmt);

        // Cộng thêm số tháng bảo hành
        this.ngayHetHan = this.ngayMua.plusMonths(sp.baoHanh);
    }

    // Tính tổng tiền thanh toán
    public long thanhTien() {
        return sp.gia * soLuong;
    }

    @Override
    public int compareTo(KhachHang o) {
        // Ngày hết hạn tăng dần
        if (!this.ngayHetHan.equals(o.ngayHetHan)) {
            return this.ngayHetHan.compareTo(o.ngayHetHan);
        }

        // Nếu cùng ngày hết hạn thì mã khách hàng tăng dần
        return this.ma.compareTo(o.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + diaChi + " "
                + sp.ma + " " + thanhTien() + " "
                + ngayHetHan.format(fmt);
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));

        HashMap<String, SanPham> mp = new HashMap<>();
        ArrayList<KhachHang> ds = new ArrayList<>();

        // Đọc danh sách sản phẩm
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            long gia = Long.parseLong(sc.nextLine());
            int baoHanh = Integer.parseInt(sc.nextLine());

            SanPham sp = new SanPham(ma, ten, gia, baoHanh);
            mp.put(ma, sp);
        }

        // Đọc danh sách khách hàng
        int m = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= m; i++) {
            String ten = sc.nextLine();
            String diaChi = sc.nextLine();
            String maSP = sc.nextLine();
            int soLuong = Integer.parseInt(sc.nextLine());
            String ngayMua = sc.nextLine();

            // Tìm sản phẩm theo mã
            SanPham sp = mp.get(maSP);

            ds.add(new KhachHang(i, ten, diaChi, sp, soLuong, ngayMua));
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