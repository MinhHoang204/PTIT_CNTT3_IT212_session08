## 1. Phân tích các trường hợp biên khi đọc chuỗi JSON từ hệ thống Core Banking cũ
Khi tích hợp dữ liệu từ hệ thống cũ, chuỗi JSON có thể chứa nhiều lỗi dữ liệu và lỗi cấu trúc. Các trường hợp biên cần xem xét:
# Nhóm lỗi về cấu trúc JSON:
1. Chuỗi JSON bị sai cú pháp: `{"id":"TX01","amount":100},`
2. JSON không phải là mảng: `{"id":"TX01","amount":100}`
3. Giá trị null: [null]
4. Mảng rỗng: []
# Nhóm lỗi về trường id:
1. Thiếu trường:`{ "amount":100 }`
2. Chuỗi rỗng: `{"id": ""}`
3. Chỉ chứa khoảng trắng: `{"id":"   "}`
# Nhóm lỗi về trường amount:
1. Giá trị âm: `{"amount": -100}`
2. Giá trị bằng 0: `{"amount":0}`
3. Dữ liệu là chuỗi: `{"amount":"abc"}`
4. Dữ liệu chứa ký tự đặc biệt: `{"amount":"1@00"}`
5. Thiếu trường amount.
# Nhóm lỗi về trường status:
1. Giá trị không hợp lệ: `{"status":"PENDING"}`
2. Sai chính tả: `{"status":"SUCESS"}`
3. Viết thường: `{ "status":"success"}`
4. Giá trị null.
# Nhóm lỗi về trường transactionDate:
1. Sai định dạng: `{"transactionDate":"2025/06/20"}`
2. Ngày không tồn tại: `"transactionDate":"2025-02-30T10:00:00"`
3. Thiếu trường.

## 2. Prompt tối ưu
Bạn là Senior Java Developer chuyên về Spring Boot và xử lý dữ liệu tích hợp từ hệ thống Legacy.
# Bối cảnh:
SecureBank cần import danh sách giao dịch từ hệ thống Core Banking cũ dưới dạng Raw JSON String. Dữ liệu có thể chứa nhiều 
lỗi dữ liệu biên.
# Nhiệm vụ:
Sinh mã nguồn Java 17 cho:
1. TransactionDTO (Java Record)
2. TransactionParser
# Yêu cầu kỹ thuật:
Sử dụng:
* Spring Boot
* Jackson ObjectMapper
* Java 17
* SLF4J Logger
Parser phải:
1. Parse JSON Array.
2. Validate từng record:
* id không được null hoặc rỗng.
* amount phải là số và > 0.
* transactionDate phải parse được sang LocalDateTime.
Nếu một record không hợp lệ:
* ghi log lỗi;
* bỏ qua record đó;
* tiếp tục xử lý các record còn lại
Nếu toàn bộ JSON sai cú pháp:
* trả về List rỗng;
* ghi log lỗi.
# Yêu cầu về chất lượng mã nguồn
* Clean Code.
* Sử dụng Optional nếu cần.
* Tách các hàm validate riêng.
* Không dùng try-catch bao quanh toàn bộ vòng lặp.
* Mỗi record lỗi không được ảnh hưởng record khác.
# Dry-run / Chain of Thought
Trước khi sinh code, hãy:
Bước 1: Liệt kê các trường hợp biên có thể xảy ra.
Bước 2: Phác thảo thuật toán từng bước.
Bước 3: Giải thích luồng xử lý của parser bằng Dry-run trên dữ liệu mẫu:
`[ 
{ 
 "id":"TX01",
 "amount":1000, 
 "status":"SUCCESS", 
 "transactionDate":"2025-06-20T10:15:30" 
}, 
{ 
 "id":"", 
 "amount":200, 
 "status":"SUCCESS", 
 "transactionDate":"2025-06-20T10:15:30" 
}, 
{ 
 "id":"TX03", 
 "amount":"abc", 
 "status":"FAILED", 
 "transactionDate":"2025-06-20T10:15:30" 
}, 
{ 
 "id":"TX04", 
 "amount":500, 
 "status":"PENDING", 
 "transactionDate":"2025-06-20T10:15:30" 
} 
]`