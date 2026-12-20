# Hướng dẫn sử dụng TkTool 1.0.17 và bảng kê kiểm tra

Nguồn: trang tktool.vercel.app (HTML, `data.js`, `app.js`), đọc ngày 20.12.2026.
Tác giả: Lương Thịnh Bá. Hỗ trợ: nhóm Zalo, YouTube youtube.com/@thinhba.

**Phạm vi đã đọc và chưa đọc**
- Đã đọc: mô tả, các bước ngắn và mẹo của cả 14 tab, quy trình dùng tab, danh sách tiêu chuẩn, cách cài đặt.
- Chưa đọc: bản thân phần mềm (file .exe), video YouTube, nội dung từng ô nhập và nút trong AutoCAD, mục "Có gì mới" (trang tải từ file `Version` trên GitHub lúc chạy).
- Các mục chưa đọc được nằm trong **Phần C**, để bạn kiểm tra rồi cập nhật cột "Kết quả kiểm tra".

---

## Phần A. Cài đặt và khởi động

1. Tải `TkTool_V1.0.17.exe` từ kho GitHub `thinhba/TKTool` (thư mục `Releases`).
2. Đóng AutoCAD, rồi chạy file vừa tải. Nếu AutoCAD đang mở, bộ cài chờ đến khi bạn đóng mới chép file.
3. Mở AutoCAD **bằng biểu tượng TkTool trên Desktop** và chọn bản AutoCAD. Bảng TkTool hiện bên cạnh vùng vẽ.
4. Mở AutoCAD theo cách thường thì không có TkTool. Nếu lỡ đóng bảng, gõ lệnh `TKTOOL`.
5. Yêu cầu: Windows 10/11 64-bit, AutoCAD hoặc Civil 3D 2021–2027, có mạng (ảnh vệ tinh, Street View, cập nhật), Edge WebView2 (Street View).
6. Khi có bản mới, TkTool báo trong AutoCAD. Tải bộ cài mới và chạy đè lên bản cũ.

**Mẹo tìm nút:** tab Cài đặt > Menu, gõ không dấu (ví dụ `sieu cao`, `khoi luong`). Bấm kết quả thì bảng tự mở đúng tab và nháy sáng nút.

## Phần B. Quy trình làm một tuyến đường (thứ tự dùng tab)

Tuyến, cọc, trắc dọc, mặt cắt và khối lượng dùng chung một bộ dữ liệu. Sửa một chỗ thì các chỗ còn lại tự cập nhật. Toàn bộ dữ liệu nằm trong file DWG, nên gửi đồng nghiệp đúng file DWG là làm tiếp được.

| Bước | Tab | Việc cần làm | Kết quả |
|---|---|---|---|
| 1 | DLBĐ (Dữ liệu bình đồ) | Chọn điểm cao độ (text, block, point, file NTD/TXT). Tạo lưới tam giác, đường bao, đồng mức. | Mô hình địa hình. Đây là nền cho cao độ cọc, trắc dọc, mặt cắt, san nền, thoát nước. |
| 2 | Tuyến | Tạo tuyến từ Pline, từ file TDTN hoặc pick đỉnh. Bố trí cong tròn và Clothoid. Thiết kế siêu cao, mở rộng. | Tim tuyến và bảng thông số. Kéo đỉnh thì cong, bảng và cọc cập nhật theo. |
| 3 | Cọc | Đặt khoảng cách, bấm Phát sinh cọc. Cọc đặc biệt TĐ, P, TC, Km, H. Nội suy cao độ. | Cọc có tên, lý trình, cao độ tự nhiên. Xuất bảng tọa độ. |
| 4 | Tr.Dọc | Vẽ trắc dọc tự nhiên và bảng dưới. Kẻ đường đỏ, bố trí cong đứng. Điền thiết kế, khai báo địa chất. | Cao độ thiết kế. Kéo đỉnh đường đỏ thì mọi mặt cắt đổi theo. |
| 5 | M.Cắt | Vẽ mặt cắt tự nhiên. Tạo mặt cắt điển hình, áp khuôn đường, taluy, rãnh, vét hữu cơ. | Mặt cắt thiết kế. Đoạn nào khác thì copy thiết kế theo phạm vi cọc. |
| 6 | KLượng | Lập mã diện tích bằng công thức (đào, đắp, kết cấu, vét, chiếm dụng). Xem trước vùng bằng Hatch preview. Tính khối lượng. | Bảng khối lượng chèn vào CAD và xuất Excel. |
| 7 | In Ấn | Chọn mẫu khung tên của đơn vị. Ghép khung bình đồ, trắc dọc, mặt cắt vào Layout. | Các tờ in và danh mục PDF xuất tự động. |

**Các tab dùng khi cần:** GGMap, 3D View, ATGT, S.Nền, Th.Nước, N.Giao, Cài đặt.

## Phần C. Bảng kê 14 tab (để bạn kiểm tra và cập nhật)

Cột "Theo trang web" là điều trang ghi. Cột "Kết quả kiểm tra" để trống cho bạn điền sau khi chạy thử trong AutoCAD (Đạt / Không / Ghi chú).

| STT | Tab | Tab con | Chức năng chính (theo trang web) | Việc cần kiểm tra | Kết quả kiểm tra |
|---|---|---|---|---|---|
| 1 | Cài đặt | Thông tin, Menu, Phím tắt | Menu cây tìm nút không dấu. Phím tắt mở tab. Kiểm tra cập nhật. | Gõ `sieu cao` có nháy đúng nút không. Bật phím tắt có chạy không. | |
| 2 | GGMap | Tải ảnh, Xuất KML, Nhập KML, Street View | VN-2000 theo tỉnh. Tải ảnh vệ tinh đúng vị trí. KML/KMZ. Street View và Ctrl + bấm để vẽ ngược về CAD. | Ảnh vệ tinh có khớp tọa độ không. Street View có hiện (cần WebView2) không. | |
| 3 | DLBĐ | Mô hình, Đồng mức, Công cụ | Nhận điểm cao độ. Lưới tam giác, đồng mức, đường bao. Rải cao độ, 3D Pline, lòng sông, mặt cắt nhanh. | Thử file NTD/TXT mẫu. Đồng mức có khớp điểm đo không. | |
| 4 | Tuyến | không có | Tạo tuyến từ Pline hoặc TDTN. Cong tròn, Clothoid. Siêu cao. Xuất .ntd/.tdtn. | Kéo đỉnh thì bảng và cọc có cập nhật không. Siêu cao có đúng TCVN 4054 / 13592 / 10380 không. | |
| 5 | Cọc | Phát sinh, Tên cọc, Cao độ, Tọa độ, Nhóm | Phát sinh cọc theo khoảng cách. Cọc TĐ, P, TC, Km, H. Nội suy cao độ. Bảng tọa độ. | Sửa tuyến xong cọc có giữ tên không. So cao độ nội suy với bản vẽ cũ. | |
| 6 | Tr.Dọc | Thể hiện, Thiết kế | Trắc dọc tự nhiên kèm bảng. Đường đỏ, cong đứng. Điền thiết kế. Địa chất. | Kéo đường đỏ thì cao độ ở mặt cắt có đổi không. | |
| 7 | M.Cắt | Thể hiện, Thiết kế, Khuôn đường | Mặt cắt tự nhiên. Mặt cắt điển hình, áp khuôn. Taluy giật cấp, rãnh, vét hữu cơ. Kiểm toán áo đường (TCCS 38/39:2022). | Áp mặt cắt điển hình cho cả tuyến. Kiểm toán áo đường xuất được Excel/PDF không. | |
| 8 | KLượng | Diện tích, Khối lượng, Bảng KL | Mã diện tích bằng công thức. Hatch preview. Tính khối lượng trung bình mặt cắt. Xuất bảng CAD và Excel. | So tổng khối lượng với cách tính tay hoặc phần mềm đang dùng. | |
| 9 | 3D View | Thiết kế mặt cắt, Mô phỏng 3D | Dựng 3D tuyến. Xuất mô phỏng ra trang HTML (three.js). Mặt nước, xe chạy. | Mở file HTML bằng trình duyệt trên máy không có AutoCAD. | |
| 10 | ATGT | Vạch sơn, Biển báo | Vẽ vạch sơn theo tuyến. Vẽ trụ và chèn biển báo. Thống kê và xuất Excel. | Bấm "Tải toàn bộ thư viện" lần đầu. Thống kê có khớp số lượng không. | |
| 11 | S.Nền | Thiết kế, Trình bày, Tổng hợp | Lô san nền, lưới ô vuông. Mặt phẳng, dốc, theo pline. Cân bằng đào đắp. Ba cách tính. Taluy. | Đối chiếu ba cách tính với hồ sơ đã có. | |
| 12 | Th.Nước | Thiết kế, Mô hình 3D | Thiết kế theo TCVN 7957:2023 trong 9 bước. Mạng cống, lưu vực, hệ số C, thủy lực (tự chọn D và độ dốc), hố ga, trắc dọc cống. | Đoạn tô đỏ có ghi chú sửa không. Hệ số C và công thức có đúng tiêu chuẩn không. | |
| 13 | N.Giao | không có | Vuốt nối hẻm và đường hiện hữu. Bó vỉa cong, cao độ vuốt, bảng khối lượng riêng. | "Tính và vẽ lại tất cả" có cập nhật mọi nút không. | |
| 14 | In Ấn | Khung tên, Bình đồ, Trắc dọc, BĐ + TD, Mặt cắt | Ghép khung xoay theo tuyến. Dùng khung tên của đơn vị. Xuất danh mục PDF. | Thêm khung tên công ty một lần, các tờ sau có tự điền số tờ, tên bản vẽ không. | |

## Phần D. Tiêu chuẩn mà phần mềm trích dẫn

| Tiêu chuẩn | Nội dung | Tab dùng |
|---|---|---|
| TCVN 4054:2005 | Đường ô tô: siêu cao, mở rộng, mặt cắt | Tuyến, M.Cắt |
| TCVN 13592:2022 | Đường đô thị: siêu cao | Tuyến |
| TCVN 10380:2014 | Đường giao thông nông thôn: đường cong, siêu cao | Tuyến |
| TCCS 38:2022/TCĐBVN | Kiểm toán kết cấu áo đường mềm, xuất Excel, PDF | M.Cắt |
| TCCS 39:2022/TCĐBVN | Kiểm toán mặt đường bê tông xi măng | M.Cắt |
| TCVN 7957:2023 | Thoát nước, mạng lưới và công trình bên ngoài | Th.Nước |
| TCVN 4447:2012 | Công tác đất: đào hào, mở rộng đáy, hố ga | Th.Nước |
| TCVN 8491:2011 | Ống nhựa: thư viện ống cống | Th.Nước |

## Phần E. Việc cần làm trước khi dùng cho hồ sơ thật

- [ ] Quét virus file .exe. Chạy thử trên máy hoặc bản vẽ mẫu, không dùng ngay trên hồ sơ chính thức.
- [ ] Hỏi tác giả (Zalo 0788 753 235) về giấy phép, giá và điều khoản. Trang web không nêu.
- [ ] Làm thử một tuyến mẫu đi hết 7 bước ở Phần B. So khối lượng với kết quả đã biết.
- [ ] Xem video hướng dẫn trên YouTube của tác giả. Bổ sung vào Phần C các ô nhập và nút mà trang web chưa mô tả.
- [ ] Ghi vào cột "Kết quả kiểm tra" rồi gửi lại cho tôi. Tôi sẽ cập nhật thành hướng dẫn đầy đủ.
