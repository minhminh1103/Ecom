# KẾ HOẠCH HOÀN THIỆN BÀI TẬP LỚN

## Giai đoạn 1: Khởi động và thiết kế hệ thống (Tuần 5 – Tuần 6)
### Công việc:
- Đọc và phân tích đề bài, xác định các chức năng chính của hệ thống
- Phân tích nghiệp vụ đấu giá (user, item, auction, bid)
- Thiết kế sơ đồ lớp (UML class diagram)
- Phân chia các lớp theo hướng đối tượng:
    - User (Bidder, Seller, Admin)
    - Item (các loại sản phẩm)
    - Auction, BidTransaction
- Áp dụng các nguyên lý OOP: đóng gói, kế thừa, đa hình, trừu tượng
- Áp dụng Design Pattern:
    - Singleton (AuctionManager)
    - Factory Method (tạo Item)
- Thiết lập môi trường:
    - Tạo repository GitHub
    - Cấu trúc project (MVC)
- Tìm hiểu và cài đặt JavaFX

### Kết quả:
- Hoàn thành bộ khung class, sẵn sàng phát triển logic

---

## Giai đoạn 2: Xây dựng logic và giao diện (Tuần 7 – Tuần 8)
### Công việc:
- Xây dựng logic đấu giá:
    - placeBid()
    - Kiểm tra giá hợp lệ
    - Cập nhật giá cao nhất
- Quản lý trạng thái:
    - OPEN → RUNNING → FINISHED
- Xây dựng giao diện JavaFX:
    - Đăng nhập / đăng ký
    - Danh sách đấu giá
    - Chi tiết sản phẩm
    - Giao diện đấu giá
- Kết nối GUI với logic nội bộ

### Kết quả:
- Hệ thống chạy được trên một máy với chức năng đấu giá cơ bản

---

## Giai đoạn 3: Xử lý đồng thời và ngoại lệ (Tuần 8 – Tuần 9)
### Công việc:
- Xử lý đa luồng:
    - synchronized / ReentrantLock
- Xây dựng exception:
    - InvalidBidException
    - AuctionClosedException
- Xử lý lỗi:
    - Giá thấp hơn hiện tại
    - Đấu giá khi đã kết thúc
- Viết Unit Test (JUnit)
- Refactor theo SOLID

### Kết quả:
- Hệ thống ổn định, xử lý đúng khi nhiều user

---

## Giai đoạn 4: Client–Server (Tuần 9 – Tuần 10)
### Công việc:
- Xây dựng Server (Java Socket)
- Multi-thread client handling
- Giao thức JSON
- Tích hợp logic vào server
- Client gửi request:
    - Login
    - Xem auction
    - Đặt giá

### Kết quả:
- Hệ thống nhiều client hoạt động được

---

## Giai đoạn 5: Realtime (Tuần 10 – Tuần 11)
### Công việc:
- Observer Pattern / broadcast socket
- Server gửi update khi có bid mới
- UI cập nhật realtime
- Không dùng polling

### Kết quả:
- Theo dõi đấu giá realtime

---

## Giai đoạn 6: Tích hợp & kiểm thử (Tuần 11 – Tuần 12)
### Công việc:
- Kết nối JavaFX với server
- Test nhiều client
- End-to-end testing
- Fix bug

### Kết quả:
- Hệ thống hoàn chỉnh

---

## Giai đoạn 7: Hoàn thiện & mở rộng (Tuần 13 – Tuần 14)
### Công việc:
- Cải thiện UI/UX
- Tối ưu code
- Tính năng nâng cao:
    - Auto-bidding
    - Anti-sniping
    - Biểu đồ giá
- Viết README:
    - Cách chạy
    - Kiến trúc
    - Phân công

### Kết quả:
- Sẵn sàng demo

---

## Giai đoạn 8: Trình bày (Tuần 15)
### Công việc:
- Làm slide:
    - Tổng quan
    - Kiến trúc
    - Demo
- Phân công trình bày
- Chạy thử demo
- Ôn câu hỏi

### Kết quả:
- Sẵn sàng trình bày bài tập