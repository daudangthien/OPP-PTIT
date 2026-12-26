/*
Input:

=== MONHOC.in
2
INT1155
Tin hoc co so 2
2
INT13162
Lap trinh voi Python
3

=== LICHGD.in
4
INT13162
5
1
Nguyen Hoang Anh
102-A2
INT1155
3
1
Nguyen Dinh Hien
201A-A3
INT1155
4
1
Nguyen Quy Sy
201A-A3
INT1155
5
1
Tran Quy Nam
201A-A3
INT1155

Output:
LICH GIANG DAY MON Tin hoc co so 2:
HP002 3 1 Nguyen Dinh Hien 201A-A3
HP003 4 1 Nguyen Quy Sy 201A-A3
HP004 5 1 Tran Quy Nam 201A-A3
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
        if (this.kip != o.kip) {
            return this.kip - o.kip;
        }

        // Họ tên giảng viên tăng dần
        return this.giangVien.compareTo(o.giangVien);
    }

    @Override
    public String toString() {
        return ma + " " + thu + " " + kip + " "
                + giangVien + " " + phong;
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

        // Đọc mã môn cần tìm ở dòng cuối
        String maTim = sc2.nextLine();

        // Sắp xếp danh sách
        Collections.sort(ds);

        // In tiêu đề
        System.out.println("LICH GIANG DAY MON "
                + mp.get(maTim).ten + ":");

        // Chỉ in các nhóm thuộc môn cần tìm
        for (LichGD x : ds) {
            if (x.mh.ma.equals(maTim)) {
                System.out.println(x);
            }
        }

        sc1.close();
        sc2.close();
    }
}