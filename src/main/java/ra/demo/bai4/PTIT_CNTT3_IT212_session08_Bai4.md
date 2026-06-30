## 1. Phác thảo các kịch bản kiểm thử biên cần thiết
# Đối với TransactionParser:
Test Case 1 – Chuỗi JSON rỗng
Test Case 2 – JSON sai định dạng
Test Case 3 – Amount âm
Test Case 4 – Amount bằng 0
Test Case 5 – Amount là chuỗi "abc"
Test Case 6 – Status không hợp lệ
Test Case 7 – TransactionDate sai định dạng
Test Case 8 – JSON hợp lệ

# Đối với LedgerBalanceCalculator:
Test Case 1 – Danh sách null
Test Case 2 – Danh sách rỗng
Test Case 3 – Danh sách chứa Account null
Test Case 4 – Balance âm
Test Case 5 – Balance bằng 0
Test Case 6 – activeOnly = true
Test Case 7 – activeOnly = false
Test Case 8 – Sai branch

## 2. Prompt kiểm thử logic
Bạn là Senior QA Engineer và Java Test Automation Engineer.
Hãy sinh bộ Unit Test hoàn chỉnh cho hai class:
1. TransactionParser
2. LedgerBalanceCalculator
Công nghệ bắt buộc
* Java 17
* JUnit 5
* Mockito
* AssertJ (nếu cần)
Yêu cầu chung:
* Code test sạch, chuẩn doanh nghiệp.
* Tên test theo quy tắc: `should_ExpectedBehavior_When_Condition`
* Sử dụng:
`@ExtendWith(MockitoExtension.class)`
`@Mock`
`@InjectMocks`
* Viết chú thích bằng tiếng Việt cho từng test case.
# PHẦN 1 – TransactionParser
Viết unit test bao phủ toàn bộ các trường hợp:
1. JSON rỗng.
2. JSON sai định dạng.
3. JSON chứa amount âm.
4. JSON chứa amount bằng 0.
5. JSON chứa amount là chuỗi "abc".
6. JSON chứa status không hợp lệ.
7. JSON chứa transactionDate sai định dạng.
8. JSON đúng định dạng.
Kiểm tra:
* kích thước List trả về;
* dữ liệu parse;
* không phát sinh Exception.
# PHẦN 2 – LedgerBalanceCalculator
Viết unit test cho:
1. accounts = null.
2. accounts rỗng.
3. accounts chứa phần tử null.
4. balance âm.
5. balance bằng 0.
6. activeOnly = true.
7. activeOnly = false.
8. branch không khớp.
Kiểm tra:
* tổng số dư;
* logic lọc ACTIVE;
* xử lý dữ liệu biên.