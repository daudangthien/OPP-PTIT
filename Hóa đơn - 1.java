/*
Input:

=== DATA1.in
2
AT
Ao thun
80000
45000
QJ
Quan Jean
220000
125000

=== DATA2.in
2
AT1 95
QJ2 105

Output:
AT1-001 Ao thun 1140000 6460000
QJ2-002 Quan Jean 3937500 9187500
*/

import java.util.*;
import java.io.*;

class SanPham {
    String ma, ten;
    long gia1, gia2;

    public SanPham(String ma, String ten, long gia1, long gia2) {
        this.ma = ma;
        this.ten = ten;
        this.gia1 = gia1;
        this.gia2 = gia2;
    }
}

class HoaDon {
    String ma;
    SanPham sp;
    int soLuong;

    public HoaDon(int id, String ma, SanPham sp, int soLuong) {
        this.ma = ma + String.format("-%03d", id);
        this.sp = sp;
        this.soLuong = soLuong;
    }

    // Tính thành tiền theo loại sản phẩm
    public long thanhTien() {
        if (ma.charAt(2) == '1') {
            return sp.gia1 * soLuong;
        }
        return sp.gia2 * soLuong;
    }

    // Tính tiền giảm giá
    public long giamGia() {
        if (soLuong >= 150) return thanhTien() * 50 / 100;
        if (soLuong >= 100) return thanhTien() * 30 / 100;
        if (soLuong >= 50) return thanhTien() * 15 / 100;
        return 0;
    }

    // Tính số tiền phải trả
    public long phaiTra() {
        return thanhTien() - giamGia();
    }

    @Override
    public String toString() {
        return ma + " " + sp.ten + " " + giamGia() + " " + phaiTra();
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("DATA1.in"));
        Scanner sc2 = new Scanner(new File("DATA2.in"));

        HashMap<String, SanPham> mp = new HashMap<>();

        // Đọc file DATA1.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            long gia1 = Long.parseLong(sc1.nextLine());
            long gia2 = Long.parseLong(sc1.nextLine());

            SanPham sp = new SanPham(ma, ten, gia1, gia2);
            mp.put(ma, sp);
        }

        // Đọc file DATA2.in
        int m = sc2.nextInt();

        for (int i = 1; i <= m; i++) {
            String ma = sc2.next();
            int soLuong = sc2.nextInt();

            // Lấy 2 ký tự đầu để tìm sản phẩm
            String maSP = ma.substring(0, 2);
            SanPham sp = mp.get(maSP);

            HoaDon hd = new HoaDon(i, ma, sp, soLuong);

            // In theo thứ tự nhập
            System.out.println(hd);
        }

        sc1.close();
        sc2.close();
    }
}