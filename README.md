Phần A – Báo cáo Thiết kế Kiến trúc
1. Thiết kế CSDL (ERD):

Voucher: id, code, status (ACTIVE/INACTIVE), expiryDate, quantity.

User: id, username, email.

UserVoucher (bảng trung gian): id, userId, voucherId, appliedDate.

 Quan hệ:

Một Voucher có thể được nhiều User sử dụng → OneToMany qua bảng trung gian.

Một User có thể dùng nhiều Voucher → OneToMany qua bảng trung gian.

2. Chiến lược xử lý Concurrency:

Lỗi “vượt quá số lượng” xảy ra khi nhiều transaction cùng đọc số lượng còn lại (ví dụ: 1) rồi cùng giảm xuống, dẫn đến số lượng âm hoặc nhiều người cùng nhận.

Giải pháp:

Optimistic Locking (@Version): mỗi lần update sẽ kiểm tra version, nếu conflict thì ném OptimisticLockException. Phù hợp khi ít tranh chấp.

Pessimistic Locking (@Lock(PESSIMISTIC_WRITE)): khóa bản ghi ngay khi đọc, chỉ một transaction được phép thao tác. Phù hợp khi tranh chấp cao (như 10 người cùng lúc).

Với bài toán voucher, Pessimistic Locking là lựa chọn an toàn hơn