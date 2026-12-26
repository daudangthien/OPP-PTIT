/*
Input:

=== MONHOC.in
2
INT1449
Phat trien ung dung cho cac thiet bi di dong
3
INT13162
Lap trinh voi Python
3

=== LICHGD.in
3
INT13162
5
4
Nguyen Trong Khanh
102-A2
INT1449
2
2
Nguyen Hoang Anh
105-A2
INT13162
5
1
Nguyen Hoang Anh
102-A2
Nguyen Hoang Anh

Output:
LICH GIANG DAY GIANG VIEN Nguyen Hoang Anh:
HP002 Phat trien ung dung cho cac thiet bi di dong 2 2 105-A2
HP003 Lap trinh voi Python 5 1 102-A2
*/

import java.util.*;
import java.io.*;

class MonHoc {
    String ma, ten;
    int soTin;

    public MonHoc(String ma, String ten, int soTin) {
        this.ma = ma;
        this.ten = ten;
        this.soTin = soTin;
    }
}

class LichGD implements Comparable<LichGD> {
    String ma, giangVien, phong;
    int thu, kip;
    MonHoc mh;

    public LichGD(int id, MonHoc mh, int thu, int kip,
                  String giangVien, String phong) {
        this.ma = String.format("HP%03d", id);
        this.mh = mh;
        this.thu = thu;
        this.kip = kip;
        this.giangVien = giangVien;
        this.phong = phong;
    }

    @Override
    public int compareTo(LichGD o) {
        // Thứ tăng dần
        if (this.thu != o.thu) {
            return this.thu - o.thu;
        }

        // Kíp học tăng dần
        return this.kip - o.kip;
    }

    @Override
    public String toString() {
        return ma + " " + mh.ten + " " + thu
                + " " + kip + " " + phong;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("LICHGD.in"));

        HashMap<String, MonHoc> mp = new HashMap<>();
        ArrayList<LichGD> ds = new ArrayList<>();

        // Đọc file MONHOC.in
        int n = Integer.parseInt(sc1.nextLine());

        for (int i = 0; i < n; i++) {
            String ma = sc1.nextLine();
            String ten = sc1.nextLine();
            int soTin = Integer.parseInt(sc1.nextLine());

            MonHoc mh = new MonHoc(ma, ten, soTin);
            mp.put(ma, mh);
        }

        // Đọc file LICHGD.in
        int m = Integer.parseInt(sc2.nextLine());

        for (int i = 1; i <= m; i++) {
            String maMH = sc2.nextLine();
            int thu = Integer.parseInt(sc2.nextLine());
            int kip = Integer.parseInt(sc2.nextLine());
            String giangVien = sc2.nextLine();
            String phong = sc2.nextLine();

            // Tìm môn học theo mã môn
            MonHoc mh = mp.get(maMH);

            ds.add(new LichGD(i, mh, thu, kip, giangVien, phong));
        }

        // Đọc tên giảng viên cần tìm ở dòng cuối
        String tenTim = sc2.nextLine();

        // Sắp xếp danh sách
        Collections.sort(ds);

        // In tiêu đề
        System.out.println("LICH GIANG DAY GIANG VIEN "
                + tenTim + ":");

        // Lọc theo tên giảng viên
        for (LichGD x : ds) {
            if (x.giangVien.equals(tenTim)) {
                System.out.println(x);
            }
        }

        sc1.close();
        sc2.close();
    }
}