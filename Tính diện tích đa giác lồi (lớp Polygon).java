/*
Input:
2
3
0 0
1 0
0 1
4
0 0
2 0
2 2
0 2

Output:
0.500
4.000
*/

import java.util.*;

class Point {
    int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Polygon {
    Point[] p;

    public Polygon(Point[] p) {
        this.p = p;
    }

    public String getArea() {
        long s = 0;
        int n = p.length;

        // Công thức tính diện tích đa giác (Shoelace)
        for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;

            s += (long) p[i].x * p[j].y
               - (long) p[i].y * p[j].x;
        }

        // Lấy trị tuyệt đối, chia 2 và in 3 chữ số thập phân
        return String.format(Locale.US, "%.3f", Math.abs(s) / 2.0);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            Point p[] = new Point[n];
            for (int i = 0; i < n; i++) {
                p[i] = new Point(in.nextInt(), in.nextInt());
            }
            Polygon poly = new Polygon(p);
            System.out.println(poly.getArea());
        }
    }
}