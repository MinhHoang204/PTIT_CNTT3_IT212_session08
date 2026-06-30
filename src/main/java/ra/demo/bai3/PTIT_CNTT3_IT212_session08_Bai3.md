## 1. Phân tích các điểm vi phạm Clean Code của đoạn mã ban đầu
Đoạn mã: `public double calc(List<Account> list, String branch, boolean activeOnly)` đang vi phạm nhiều nguyên tắc Clean
Code và Production Code.
1. Tên hàm và biến không có ý nghĩa
2. Code bị lồng if-else quá sâu
3. Dễ phát sinh NullPointerException
4. Hard-code giá trị
5. Không ghi log
6. Không tận dụng Java hiện đại
7. Không tối ưu cho Spring Boot
## 2. Chuỗi Prompt Refinement Chain
# Vòng 1 – Robustness & Clean Code
Bạn là Senior Java Developer và chuyên gia Clean Code.
Yêu cầu:
1. Áp dụng Guard Clauses hoặc Return Early.
2. Loại bỏ if-else lồng nhau sâu.
3. Đổi tên:
* calc → calculateTotalBalance
* list → accounts
* a → account
* total → totalBalance
4. Tránh NullPointerException.
5. Không thay đổi business logic.
6. Giải thích các thay đổi trước khi xuất code.
# Vòng 2 – Maintainability & OOP
Tiếp tục cải tiến phiên bản ở vòng trước.
Yêu cầu:
1. Chuyển toàn bộ vòng lặp sang Java 17 Stream API.
2. Tách các điều kiện filter thành các Predicate dễ đọc.
3. Nếu class chạy trong Spring Boot:
* thêm @Service;
* thêm @Transactional(readOnly = true).
4. Viết code theo chuẩn Production-ready.
5. Giải thích lý do lựa chọn Stream API.
6. Xuất lại toàn bộ class hoàn chỉnh.
# Vòng 3 – Logging & Context Tuning
Tiếp tục cải tiến phiên bản trước.
Yêu cầu:
1. Tích hợp Lombok: @Slf4j
2. Ghi log:
* branch đang tính;
* activeOnly;
* số lượng account được duyệt;
* tổng số dư tính được.
3. Log ở mức: log.info().
4. Giữ nguyên business logic.
5. Mã nguồn cuối cùng phải đạt chuẩn Production-ready của doanh nghiệp.
6. Xuất toàn bộ mã nguồn Java hoàn chỉnh và giải thích ngắn gọn các cải tiến.