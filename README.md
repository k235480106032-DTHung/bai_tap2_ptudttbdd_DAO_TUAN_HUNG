# PolyDice - Tung Xúc Xắc Đa Diện

## 1. Giới thiệu ứng dụng
**PolyDice - Tung Xúc Xắc Đa Diện** là ứng dụng Android mô phỏng tung các loại xúc xắc đa diện phổ biến trong các trò chơi nhập vai (RPG), board game như D&D hoặc dùng cho các hoạt động chọn số ngẫu nhiên trực quan.

## 2. Ý tưởng & Quy trình phát triển
Ứng dụng được thiết kế tối giản, hiện đại theo chuẩn **Material Design 3**, tập trung vào trải nghiệm trực quan: mỗi loại xúc xắc đều có hình dạng mặt cắt hình học đặc trưng được vẽ trực tiếp bằng **Android Canvas** và hiển thị con số khắc rõ nét ở chính giữa bề mặt. Dự án được xây dựng theo quy trình **Vibe Coding** với sự hỗ trợ của **Google AI Studio**.

## 3. Chức năng chính
- **Hỗ trợ 6 loại xúc xắc đa diện:**
  - **D4** (1–4): Hình tam giác đều
  - **D6** (1–6): Hình vuông bo góc (mặc định khi mở ứng dụng)
  - **D8** (1–8): Hình thoi / bát diện
  - **D10** (1–10): Hình diều / ngũ giác nhọn
  - **D12** (1–12): Hình ngũ giác đều
  - **D20** (1–20): Hình lục giác đều có đường chia mặt icosahedron
- **Tùy chỉnh màu sắc riêng cho từng viên xúc xắc:** Cung cấp bảng 6 màu (Đỏ, Xanh dương, Xanh lá, Cam, Tím, Xám đen) lưu riêng trong bộ nhớ ứng dụng cho từng loại xúc xắc; chữ số luôn tự động đảm bảo độ tương phản rõ nét.
- **Hiệu ứng tung xúc xắc mượt mà:** Kết hợp animation xoay, nảy nhẹ và nhảy số ngẫu nhiên liên tục khoảng 360ms trước khi chốt kết quả.
- **Thông báo kết quả đặc biệt:** Hiển thị *"Tuyệt đối! (Max)"* màu xanh lá khi ra giá trị cao nhất và *"Xui quá! (1)"* màu đỏ khi ra số 1.
- **Lịch sử tung xúc xắc:** Lưu tự động 5 lần tung gần nhất (ví dụ: `D20: 18 • D6: 4`) và hỗ trợ nút **Xóa lịch sử**.
- **Màn hình thông tin:** Giới thiệu dự án và thông tin tác giả chi tiết.

## 4. Công nghệ sử dụng
- **Ngôn ngữ lập trình:** Kotlin
- **Giao diện:** XML Layout, AppCompat, Material Components for Android (Material Design 3)
- **Đồ họa thuần Android:** Custom View (`PolyDiceView`) vẽ bằng `Canvas`, `Path`, `Paint` và Vector Drawable (không phụ thuộc ảnh bitmap hay thư viện bên thứ ba)
- **Môi trường phát triển:** Android Studio (Compile SDK 35, Min SDK 24, JDK 17)

## 5. Thông tin tác giả
- **Họ và tên:** Đào Tuấn Hưng
- **Mã sinh viên:** K235480106032
- **Lớp:** 59KMT.KTP
- **Học phần:** Phát triển ứng dụng trên thiết bị di động (Android) - Mã TEE0419
