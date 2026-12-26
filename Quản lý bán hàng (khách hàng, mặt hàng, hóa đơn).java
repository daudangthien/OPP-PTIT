
/*
Input:

=== KH.in
2
Nguyen Van Nam
Nam
12/12/1997
Mo Lao-Ha Dong-Ha Noi
Tran Van Binh
Nam
11/14/1995
Phung Khoang-Nam Tu Liem-Ha Noi

=== MH.in
2
Ao phong tre em
Cai
25000
41000
Ao khoac nam
Cai
240000
515000

=== HD.in
3
KH001 MH001 2
KH001 MH002 3
KH002 MH002 4

Output:
HD001 Nguyen Van Nam Mo Lao-Ha Dong-Ha Noi Ao phong tre em Cai 25000 41000 2 82000
HD002 Nguyen Van Nam Mo Lao-Ha Dong-Ha Noi Ao khoac nam Cai 240000 515000 3 1545000
HD003 Tran Van Binh Phung Khoang-Nam Tu Liem-Ha Noi Ao khoac nam Cai 240000 515000 4 2060000
*/

import java.util.*;
import java.io.*;

class KhachHang {
    String ma, ten, gioiTinh, ngaySinh, diaChi;

    public KhachHang(int id, String ten, String gioiTinh,
                     String ngaySinh, String diaChi) {
        this.ma = String.format("KH%03d", id);
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }
}

class MatHang {
    String ma, ten, donVi;
    long giaMua, giaBan;

    public MatHang(int id, String ten, String donVi,
                   long giaMua, long giaBan) {
        this.ma = String.format("MH%03d", id);
        this.ten = ten;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }
}

class HoaDon {
    String ma;
    KhachHang kh;
    MatHang mh;
    int soLuong;

    public HoaDon(int id, KhachHang kh, MatHang mh, int soLuong) {
        this.ma = String.format("HD%03d", id);
        this.kh = kh;
        this.mh = mh;
        this.soLuong = soLuong;
    }

    // Tính thành tiền
    public long thanhTien() {
        return mh.giaBan * soLuong;
    }

    @Override
    public String toString() {
        return ma + " " + kh.ten + " " + kh.diaChi + " "
                + mh.ten + " " + mh.donVi + " "
                + mh.giaMua + " " + mh.giaBan + " "
                + soLuong + " " + thanhTien();
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("KH.in"));
        Scanner sc2 = new Scanner(new File("MH.in"));
        Scanner sc3 = new Scanner(new File("HD.in"));

        HashMap<String, KhachHang> dsKH = new HashMap<>();
        HashMap<String, MatHang> dsMH = new HashMap<>();
        ArrayList<HoaDon> ds = new ArrayList<>();

        // Đọc file KH.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 1; i <= n; i++) {
            String ten = sc1.nextLine();
            String gioiTinh = sc1.nextLine();
            String ngaySinh = sc1.nextLine();
            String diaChi = sc1.nextLine();

            KhachHang kh = new KhachHang(i, ten, gioiTinh,
                                        ngaySinh, diaChi);

            dsKH.put(kh.ma, kh);
        }

        // Đọc file MH.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 1; i <= m; i++) {
            String ten = sc2.nextLine();
            String donVi = sc2.nextLine();
            long giaMua = Long.parseLong(sc2.nextLine());
            long giaBan = Long.parseLong(sc2.nextLine());

            MatHang mh = new MatHang(i, ten, donVi, giaMua, giaBan);

            dsMH.put(mh.ma, mh);
        }

        // Đọc file HD.in
        int k = sc3.nextInt();

        for (int i = 1; i <= k; i++) {
            String maKH = sc3.next();
            String maMH = sc3.next();
            int soLuong = sc3.nextInt();

            // Tìm khách hàng và mặt hàng theo mã
            KhachHang kh = dsKH.get(maKH);
            MatHang mh = dsMH.get(maMH);

            // Tạo hóa đơn
            ds.add(new HoaDon(i, kh, mh, soLuong));
        }

        // In hóa đơn theo thứ tự nhập
        for (HoaDon x : ds) {
            System.out.println(x);
        }

        sc1.close();
        sc2.close();
        sc3.close();
    }
}