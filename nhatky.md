# Nhật ký thực hiện Bài tập số 2: Vibe coding ứng dụng Android với AI Studio

* **Họ và tên:** Đào Tuấn Hưng
* **Lớp:** K59KTP.K01
* **Mã số sinh viên:** K235480106032
* **Trường:** Đại học Kỹ thuật Công Nghiệp Thái Nguyên - TNUT

---

* **Tên ứng dụng:** PolyDice - Tung Xúc Xắc Đa Diện
* **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419

---

## Bước 1. Xây dựng ý tưởng và tinh chỉnh Prompt

### 1.1. Ý tưởng ban đầu và yêu cầu đặt ra
Em chọn xây dựng ứng dụng **PolyDice - Tung Xúc Xắc Đa Diện** phục vụ nhu cầu giải trí và chơi board game. Các yêu cầu chính bao gồm:
* **Giao diện (UI/UX):** Thiết kế tối giản theo chuẩn Material Design 3. Gồm 2 màn hình:
    * `MainActivity`: Thanh tiêu đề có nút mở trang thông tin, hàng nút chọn loại xúc xắc (`D4`, `D6`, `D8`, `D10`, `D12`, `D20`), khu vực trung tâm vẽ hình khối đặc trưng của từng loại xúc xắc và khắc số kết quả ngay chính giữa như xúc xắc thật, thanh chọn 6 màu sắc tùy chỉnh cho từng viên xúc xắc, nút lớn **"LẮC XÚC XẮC"**, và khu vực hiển thị lịch sử 5 lần tung gần nhất kèm nút xóa.
    * `AboutActivity`: Hiển thị tên ứng dụng, mô tả sơ bộ dự án, công nghệ sử dụng, thông tin tác giả và nút quay lại.
* **Chức năng & Luật chơi:** Chọn loại xúc xắc nào thì sinh số ngẫu nhiên từ `1` đến số mặt đó. Có hiệu ứng xoay/nảy nhẹ khi tung, ghi nhớ màu sắc riêng cho từng loại xúc xắc, thông báo đặc biệt khi ra số lớn nhất (*Tuyệt đối! (Max)*) hoặc số `1` (*Xui quá! (1)*), và tự động lưu lịch sử 5 lượt gần nhất.
* **Yêu cầu kỹ thuật:** Sử dụng Kotlin và XML Views thuần (Custom View vẽ bằng Canvas) để không phụ thuộc thư viện ngoài phức tạp, dễ biên dịch APK bằng Android Studio.

> *Xây dựng ý tưởng và tinh chỉnh Prompt qua AI.*

<img width="1920" height="1080" alt="1  xây dựng ý tưởng từ ai" src="https://github.com/user-attachments/assets/79ea8302-6676-4d22-8586-93639ac38a9e" />

### 1.2. Quá trình trao đổi với AI và Prompt cuối cùng
Sau khi trao đổi để bổ sung thêm các loại xúc xắc đa diện (ngoài D6), yêu cầu khắc số trực tiếp lên bề mặt hình khối và tính năng tùy chỉnh màu sắc, em chốt được **Prompt hoàn chỉnh** dùng cho Google AI Studio:

```text
Hãy đóng vai một lập trình viên Android chuyên nghiệp. Hãy tạo mã nguồn hoàn chỉnh cho một ứng dụng Android đơn giản tên là "PolyDice - Tung Xúc Xắc Đa Diện" sử dụng ngôn ngữ Kotlin và giao diện XML (AppCompat / Material Design 3) để dễ dàng mở và biên dịch ra APK bằng Android Studio mà không gặp lỗi thư viện.

### 1. Cấu trúc ứng dụng (Gồm 2 Activity)
1. MainActivity (Màn hình chính - Tung xúc xắc):
   - Thanh tiêu đề hiển thị tên app "PolyDice" và một nút/icon "Thông tin" ở góc phải để mở AboutActivity.
   - Hàng nút chọn loại xúc xắc (cuộn ngang hoặc 2 hàng gọn gàng): D4, D6, D8, D10, D12, D20. Mặc định chọn D6. Nút đang được chọn có màu nền nổi bật.
   - Khu vực trung tâm là một Custom View (hoặc ImageView/FrameLayout vẽ bằng Vector/Canvas thuần Android) hiển thị đúng hình dáng mặt cắt đặc trưng của từng loại xúc xắc (D4: tam giác, D6: hình vuông bo góc, D8: hình thoi/bát diện, D10: hình diều/ngũ giác nhọn, D12: ngũ giác đều, D20: lục giác đều có vài nét chia mặt nhẹ nhàng). Con số kết quả phải được khắc/in rõ nét ngay chính giữa bề mặt viên xúc xắc như xúc xắc thật.
   - Ngay bên dưới viên xúc xắc là 1 hàng nhỏ gồm 6 chấm tròn chọn màu (ví dụ: Đỏ, Xanh dương, Xanh lá, Cam, Tím, Xám đen) để người dùng tùy chỉnh màu sắc cho từng viên xúc xắc.
   - Nút bấm lớn ở phía dưới ghi "LẮC XÚC XẮC".
   - Một dòng thông báo nhỏ dưới kết quả (chỉ hiện khi ra số lớn nhất hoặc số 1).
   - Khu vực hiển thị lịch sử 5 lần tung gần nhất (định dạng: "D20: 18", "D6: 4") kèm nút nhỏ "Xóa lịch sử".

2. AboutActivity (Màn hình thông tin dự án và tác giả):
   - Tên ứng dụng: PolyDice - Tung Xúc Xắc Đa Diện.
   - Giới thiệu sơ bộ về dự án: Ứng dụng hỗ trợ tung xúc xắc đa diện (D4, D6, D8, D10, D12, D20) có thể tùy chỉnh màu sắc từng viên xúc xắc, được xây dựng theo quy trình Vibe Coding bằng Google AI Studio.
   - Thông tin tác giả:
     + Họ và tên: Đào Tuấn Hưng
     + Mã sinh viên: K235480106032
     + Lớp: 59KMT.KTP
     + Học phần: Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419
   - Nút "Quay lại" để trở về MainActivity.

### 2. Chức năng và logic xử lý
- Sinh số ngẫu nhiên đúng trong khoảng từ 1 đến số mặt của loại xúc xắc đang chọn (D4: 1..4, D6: 1..6, D8: 1..8, D10: 1..10, D12: 1..12, D20: 1..20).
- Mỗi loại xúc xắc lưu riêng màu sắc người dùng đã chọn (dùng MutableMap trong bộ nhớ ứng dụng). Khi chuyển qua lại giữa các loại xúc xắc, viên nào giữ đúng màu viên đó. Chữ số khắc trên xúc xắc luôn có màu tương phản rõ ràng (màu trắng trên nền đậm).
- Khi bấm "LẮC XÚC XẮC", tạo hiệu ứng animation xoay/nảy nhẹ và nhảy số ngẫu nhiên liên tục khoảng 300-400ms rồi dừng ở kết quả cuối cùng.
- Nếu kết quả đạt giá trị cao nhất (ví dụ D20 ra 20) thì hiện chữ "Tuyệt đối! (Max)" màu xanh lá; nếu ra 1 thì hiện "Xui quá! (1)" màu đỏ.
- Lưu mỗi kết quả vào đầu danh sách lịch sử (tối đa 5 mục gần nhất). Bấm "Xóa lịch sử" sẽ làm trống danh sách.
- Toàn bộ văn bản giao diện hiển thị bằng tiếng Việt.

### 3. Yêu cầu đầu ra
- Cung cấp đầy đủ cấu trúc thư mục Android Studio chuẩn (build.gradle, settings.gradle, AndroidManifest.xml, các file code Kotlin bao gồm Custom View vẽ hình xúc xắc, các file layout XML và resources).
- Kèm theo file README.md viết bằng tiếng Việt giới thiệu đầy đủ về tên ứng dụng, ý tưởng, chức năng chính, công nghệ sử dụng và thông tin tác giả ở trên.
- Không sử dụng thư viện ngoài không cần thiết hoặc file ảnh bitmap để đảm bảo có thể build APK ngay trên Android Studio mà không lỗi.
```
> *Prompt ý tưởng qua AI.*

<img width="1920" height="1080" alt="2  prompt ý tưởng" src="https://github.com/user-attachments/assets/95d1b1ad-0c7d-4cc4-bc6f-b9527e8675b4" />

---

## Bước 2. Sinh mã nguồn bằng Google AI Studio và Push lên GitHub

### 2.1. Sinh mã nguồn bằng Google AI Studio
Dán prompt đã tinh chỉnh vào Google AI Studio để sinh toàn bộ mã nguồn dự án Android Studio (`MainActivity.kt`, `AboutActivity.kt`, `PolyDiceView.kt`, `DiceType.kt`, các file layout XML, cấu hình Gradle) cùng file `README.md`.

> *Mã nguồn mà AI Studio đã sinh ra.*

<img width="1920" height="1080" alt="2  danh sách file mà AI Studio đã sinh ra" src="https://github.com/user-attachments/assets/725275f9-e13c-45b5-a74e-0fd071fc9393" />

### 2.2. Push mã nguồn lên GitHub
Khởi tạo Git tại thư mục dự án, tạo repository `bai_tap2_ptudttbdd_DAO_TUAN_HUNG` ở chế độ **Public** trên tài khoản `k235480106032-DTHung`, sau đó thực hiện commit và push toàn bộ mã nguồn, `README.md`, `nhatky.md` và thư mục `images/` lên GitHub.

> *Repository cùng với bộ mã nguồn, `README.md`, `nhatky.md` và thư mục `images/`.*

<img width="1920" height="1080" alt="2  Giao diện repo GitHub ở chế độ Public đã có đầy đủ mã nguồn" src="https://github.com/user-attachments/assets/1e90f704-e2d8-4f4b-8868-626f3bbed02a" />

---

## Bước 3. Clone về Android Studio và Biên dịch APK

Clone repository từ GitHub về máy bằng Android Studio, mở đúng thư mục con `PolyDice/` để Gradle đồng bộ (Gradle Sync). 

> *Repository lấy từ GitHub về máy bằng Android Studio.*

<img width="1920" height="1080" alt="5  đồng bộ Gradle Sync" src="https://github.com/user-attachments/assets/9a013c56-35ac-4d4b-acf9-7af5e3ee1b0b" />

Sau khi Sync hoàn tất không có lỗi, tiến hành biên dịch ứng dụng qua menu **Build -> Generate App Bundles or APKs -> Generate APKs** và xuất thành công file `app-debug.apk`.

> *Đã xuất thành công file `app-debug.apk.*

<img width="1920" height="1080" alt="7  đã build hoàn thành" src="https://github.com/user-attachments/assets/627dc01e-afac-4e88-916a-c87ae0be92ac" />

---

## Bước 4. Chạy thử ứng dụng

Chạy thử nghiệm ứng dụng **PolyDice** trên máy ảo Android Emulator (`Medium Phone API 37.0`), và trên máy điện thoại thật. Kiểm tra các tính năng: chuyển đổi giữa 6 loại xúc xắc (`D4` đến `D20`), đổi màu sắc từng viên xúc xắc, bấm nút **LẮC XÚC XẮC**, kiểm tra lịch sử và chuyển sang trang **Thông tin tác giả (`AboutActivity`)**.

> *Ứng dụng chạy trên máy ảo.*

<img width="1920" height="1080" alt="1  chạy app xúc xắc " src="https://github.com/user-attachments/assets/bc49d07c-b409-48f8-a113-94d13a306195" />

<img width="1920" height="1080" alt="2  thông tin tác giả" src="https://github.com/user-attachments/assets/074dd459-d02a-4377-a49b-6795231a0975" />

> *Ứng dụng chạy trên máy điện thoại thật.*

<img width="870" height="1884" alt="1  cài ứng dụng trên máy thật" src="https://github.com/user-attachments/assets/a1c6be8c-6966-43a9-97af-b277d9e8f84c" />

<img width="870" height="1884" alt="2  ứng dụng xúc xắc" src="https://github.com/user-attachments/assets/71d7fcc0-7def-4ec2-9a22-5a7e7a3ec957" />

<img width="870" height="1884" alt="3  thông tin tác giả" src="https://github.com/user-attachments/assets/c7b99bb3-e69c-41ff-946e-5488582eccce" />
