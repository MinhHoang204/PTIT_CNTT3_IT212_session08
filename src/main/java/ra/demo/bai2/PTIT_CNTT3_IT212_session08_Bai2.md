Bạn là một Senior Java Developer và Java Debugger chuyên nghiệp, có kinh nghiệm phân tích Stack Trace, JDBC và thiết
kế cơ chế xử lý ngoại lệ an toàn trong hệ thống ngân hàng.
# Bối cảnh:
Khi chạy chức năng lưu giao dịch vào cơ sở dữ liệu quan hệ, hệ thống bị sập và xuất hiện lỗi DataIntegrityViolationException.
# Yêu cầu phân tích:
Bước 1:
Giải nghĩa từng phần của Stack Trace:
* Ngoại lệ gì?
* Constraint nào bị vi phạm?
* Giá trị nào gây lỗi?
* Dòng code nào gây ra lỗi?
Bước 2: Xác định Root Cause (nguyên nhân gốc rễ).
Bước 3: Giải thích tại sao lỗi này không nên để cơ sở dữ liệu phát hiện ở thời điểm INSERT.
# Yêu cầu sửa mã nguồn:
Refactor phương thức saveTransaction() theo các tiêu chí:
1. Trước khi INSERT phải kiểm tra: SELECT COUNT(*) FROM users WHERE id = ?
2. Nếu userId không tồn tại: throw new UserNotFoundException("User with id " + userId + " does not exist");
3. Chỉ thực hiện INSERT khi user tồn tại.
4. Sử dụng:
* try-with-resources
* PreparedStatement
* ResultSet
* Custom Exception UserNotFoundException
5. Viết lại đầy đủ:
* class UserNotFoundException
* class TransactionRepository đã sửa.
# Yêu cầu đầu ra
Trả lời theo cấu trúc:
1. Giải nghĩa Stack Trace
2. Root Cause
3. Hướng khắc phục
4. Mã nguồn Java hoàn chỉnh sau khi sửa
5. Giải thích vì sao giải pháp mới an toàn hơn.