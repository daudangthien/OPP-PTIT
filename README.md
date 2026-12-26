# Bài tập lập trình hướng đối tượng Java – PTIT

19 lời giải Java 17 để ôn thi OOP tại PTIT. Mỗi bài có mã nguồn riêng và ví dụ **Input / Output** ở đầu file. Chọn tên bài trong bảng để xem lời giải.

**[Chạy thử một bài](#chạy-thử-một-bài)** · [Ôn thi PTIT](https://onthiptit.com/)

## Danh sách bài tập

### Xâu ký tự và tập hợp

| Bài tập | Nội dung ôn tập | Dữ liệu vào |
|---|---|---|
| [Tích chữ số vị trí chẵn và tổng chữ số vị trí lẻ](./Tích%20chữ%20số%20vị%20trí%20chẵn%20và%20tổng%20chữ%20số%20vị%20trí%20lẻ.java) | Duyệt theo vị trí, bỏ qua số 0 khi nhân | `System.in` |
| [Chuyển đổi dãy chữ số thành số nhị phân và giá trị thập phân](./Chuyển%20đổi%20dãy%20chữ%20số%20thành%20số%20nhị%20phân%20và%20giá%20trị%20thập%20phân.java) | Lọc ký tự bằng `StringBuilder`, đổi cơ số bằng `Long.parseLong` | `DATA.in` |
| [Liệt kê số nguyên tố có từ 3 chữ số trở lên](./Liệt%20kê%20số%20nguyên%20tố%20có%20từ%203%20chữ%20số%20trở%20lên.java) | Kiểm tra số nguyên tố, loại trùng và sắp xếp bằng `TreeSet` | `DAYSO.DAT` |
| [Tạo địa chỉ email PTIT và loại bỏ tên trùng lặp](./Tạo%20địa%20chỉ%20email%20PTIT%20và%20loại%20bỏ%20tên%20trùng%20lặp.java) | Chuẩn hóa họ tên, phân biệt trùng tên với trùng email | `DANHSACH.in` |

### Lớp, đối tượng và tính toán

| Bài tập | Nội dung ôn tập | Dữ liệu vào |
|---|---|---|
| [Tính diện tích đa giác lồi (lớp Polygon)](./Tính%20diện%20tích%20đa%20giác%20lồi%20%28lớp%20Polygon%29.java) | Biểu diễn đỉnh bằng `Point`, tính diện tích bằng công thức dây giày | `System.in` |
| [Sắp xếp danh sách phim](./Sắp%20xếp%20danh%20sách%20phim.java) | Liên kết phim với thể loại, sắp xếp theo ba tiêu chí | `System.in` |
| [Hóa đơn - 1](./Hóa%20đơn%20-%201.java) | Tra đơn giá theo mã sản phẩm, tính chiết khấu theo số lượng | `DATA1.in`, `DATA2.in` |
| [Quản lý bán hàng (khách hàng, mặt hàng, hóa đơn)](./Quản%20lý%20bán%20hàng%20%28khách%20hàng,%20mặt%20hàng,%20hóa%20đơn%29.java) | Ghép khách hàng với mặt hàng, tính thành tiền bằng `long` | `KH.in`, `MH.in`, `HD.in` |
| [Danh sách đội thi ICPC Quốc gia](./Danh%20sách%20đội%20thi%20ICPC%20Quốc%20gia.java) | Sắp xếp theo trường và tên đội trước khi cấp mã | `INSTITUTION.in`, `REGISTER.in` |

### Ngày giờ và lịch trình

| Bài tập | Nội dung ôn tập | Dữ liệu vào |
|---|---|---|
| [Tính ngày hết hạn bảo hành](./Tính%20ngày%20hết%20hạn%20bảo%20hành.java) | Cộng tháng bằng `LocalDate.plusMonths` | `MUAHANG.in` |
| [Quản lý khách sạn](./Quản%20lý%20khách%20sạn.java) | Tính số ngày lưu trú và làm tròn tiền bằng `BigDecimal` | `DATA.in` |
| [Lịch giảng dạy theo môn học](./Lịch%20giảng%20dạy%20theo%20môn%20học.java) | Lọc theo mã môn, sắp xếp theo thứ, kíp và giảng viên | `MONHOC.in`, `LICHGD.in` |
| [Lịch giảng dạy theo giảng viên](./Lịch%20giảng%20dạy%20theo%20giảng%20viên.java) | Lọc theo tên giảng viên, sắp xếp theo thứ và kíp | `MONHOC.in`, `LICHGD.in` |
| [Sắp xếp lịch thi](./Sắp%20xếp%20lịch%20thi.java) | So sánh ngày và giờ bằng `LocalDateTime`, giữ thứ tự trong cùng ca | `MONTHI.in`, `CATHI.in`, `LICHTHI.in` |

### Ghép dữ liệu và lập danh sách

| Bài tập | Nội dung ôn tập | Dữ liệu vào |
|---|---|---|
| [Quản lý bài tập nhóm](./Quản%20lý%20bài%20tập%20nhóm.java) | Ghép sinh viên với bài tập theo số nhóm | `SINHVIEN.in`, `BAITAP.in`, `NHOM.in` |
| [Tính giờ chuẩn giảng dạy cho giảng viên](./Tính%20giờ%20chuẩn%20giảng%20dạy%20cho%20giảng%20viên.java) | Cộng dồn giờ dạy, giữ thứ tự nhập của giảng viên | `MONHOC.in`, `GIANGVIEN.in`, `GIOCHUAN.in` |
| [Bảng điểm theo lớp](./Bảng%20điểm%20theo%20lớp.java) | Chuẩn hóa họ tên, lọc theo lớp và giữ định dạng điểm | `SINHVIEN.in`, `MONHOC.in`, `BANGDIEM.in` |
| [Danh sách giao nhiệm vụ thực tập cơ sở](./Danh%20sách%20giao%20nhiệm%20vụ%20thực%20tập%20cơ%20sở.java) | Ghép sinh viên với đề tài, sắp xếp theo tên đề tài và mã sinh viên | `SINHVIEN.in`, `DETAI.in`, `NHIEMVU.in` |
| [Hội đồng báo cáo thực tập cơ sở](./Hội%20đồng%20báo%20cáo%20thực%20tập%20cơ%20sở.java) | Nhóm theo hội đồng và in tiêu đề một lần cho mỗi nhóm | `SINHVIEN.in`, `DETAI.in`, `HOIDONG.in` |

## Chạy thử một bài

Mỗi bài đều khai báo `public class Main`. Hãy sao chép **một bài** thành `Main.java` trong thư mục riêng để tránh trùng tên lớp khi biên dịch.

### Bài đọc từ bàn phím

Với JDK 17, mở Terminal tại thư mục gốc của dự án và chạy các lệnh sau trên macOS hoặc Linux.

```bash
workdir=$(mktemp -d)
cp "Tích chữ số vị trí chẵn và tổng chữ số vị trí lẻ.java" "$workdir/Main.java"
javac -encoding UTF-8 "$workdir/Main.java"
java -cp "$workdir" Main
```

Nhập dữ liệu mẫu rồi nhấn Enter sau dòng cuối.

```text
3
12345678
20000
22334455667788
```

Kết quả mong đợi

```text
105 20
2 0
40320 35
```

### Bài đọc từ file

Ví dụ với bài **Hóa đơn - 1**, chạy các lệnh sau từ thư mục gốc. Hai file đầu vào được tạo trong thư mục tạm để giữ nguyên dữ liệu của các bài khác.

```bash
workdir=$(mktemp -d)
cp "Hóa đơn - 1.java" "$workdir/Main.java"
printf '%s\n' 2 AT "Ao thun" 80000 45000 QJ "Quan Jean" 220000 125000 > "$workdir/DATA1.in"
printf '%s\n' 2 "AT1 95" "QJ2 105" > "$workdir/DATA2.in"
(cd "$workdir" && javac -encoding UTF-8 Main.java && java Main)
```

Kết quả mong đợi

```text
AT1-001 Ao thun 1140000 6460000
QJ2-002 Quan Jean 3937500 9187500
```

Khi thử bài khác, đặt các file dữ liệu đúng tên trong thư mục chạy chương trình. Các dòng như `=== DATA1.in` trong chú thích chỉ dùng để phân cách từng phần. Bỏ các dòng này khi sao chép dữ liệu vào file.
