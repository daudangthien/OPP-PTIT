/*
Input:
2 3
Hai huoc
Tinh cam
TL001
25/11/2021
Phim so 1
10
TL001
04/12/2021
Phim so 2
15
TL002
25/11/2021
Phim so 3
5

Output:
P001 Hai huoc 25/11/2021 Phim so 1 10
P003 Tinh cam 25/11/2021 Phim so 3 5
P002 Hai huoc 04/12/2021 Phim so 2 15
*/

import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class TheLoai {
    String ma, ten;

    public TheLoai(int id, String ten) {
        this.ma = String.format("TL%03d", id);
        this.ten = ten;
    }
}

class Phim implements Comparable<Phim> {
    String ma, ten;
    LocalDate ngay;
    int soTap;
    TheLoai theLoai;

    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Phim(int id, TheLoai theLoai, String ngay, String ten, int soTap) {
        this.ma = String.format("P%03d", id);
        this.theLoai = theLoai;
        this.ngay = LocalDate.parse(ngay, fmt);
        this.ten = ten;
        this.soTap = soTap;
    }

    @Override
    public int compareTo(Phim o) {
        // Ngày khởi chiếu tăng dần
        if (!this.ngay.equals(o.ngay)) {
            return this.ngay.compareTo(o.ngay);
        }

        // Tên phim tăng dần
        if (!this.ten.equals(o.ten)) {
            return this.ten.compareTo(o.ten);
        }

        // Số tập giảm dần
        return Integer.compare(o.soTap, this.soTap);
    }

    @Override
    public String toString() {
        return ma + " " + theLoai.ten + " " + ngay.format(fmt)
                + " " + ten + " " + soTap;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sc.nextLine();

        HashMap<String, TheLoai> mp = new HashMap<>();

        // Nhập danh sách thể loại
        for (int i = 1; i <= n; i++) {
            TheLoai tl = new TheLoai(i, sc.nextLine());
            mp.put(tl.ma, tl);
        }

        ArrayList<Phim> ds = new ArrayList<>();

        // Nhập danh sách phim
        for (int i = 1; i <= m; i++) {
            String maTL = sc.nextLine();
            String ngay = sc.nextLine();
            String ten = sc.nextLine();
            int soTap = Integer.parseInt(sc.nextLine());

            ds.add(new Phim(i, mp.get(maTL), ngay, ten, soTap));
        }

        // Sắp xếp danh sách phim
        Collections.sort(ds);

        // In kết quả
        for (Phim p : ds) {
            System.out.println(p);
        }
    }
}