# Phần 1. Phân tích logic

Để xây dựng hệ thống phân quyền cho nền tảng Game Arcade, em sẽ kết hợp cả phân quyền theo URL (requestMatchers) và phân quyền theo phương thức (@PreAuthorize, @Secured).

Đối với requestMatchers trong SecurityConfig, em sử dụng để kiểm soát quyền truy cập theo từng nhóm API. Ví dụ, chỉ ADMIN được truy cập các API thuộc "/admin/**", MODERATOR và ADMIN được truy cập "/moderator/**", còn các API như "/games/**" hoặc "/profile/**" yêu cầu người dùng phải đăng nhập. Cách này giúp chặn các truy cập không hợp lệ ngay từ lớp bảo mật đầu tiên, dễ quản lý và dễ mở rộng.

Tuy nhiên, nhiều nghiệp vụ cần kiểm tra thêm dữ liệu đầu vào hoặc thông tin người dùng hiện tại nên chỉ sử dụng requestMatchers là chưa đủ. Vì vậy, em sử dụng @PreAuthorize để xử lý các điều kiện phân quyền phức tạp bằng SpEL. Ví dụ, người dùng chỉ được xem hồ sơ của chính mình hoặc ADMIN được xem tất cả hồ sơ.

Đối với các chức năng chỉ cần kiểm tra vai trò đơn giản, em sử dụng @Secured vì cú pháp ngắn gọn và dễ đọc. Ví dụ, chỉ ADMIN được xem thống kê hệ thống hoặc chỉ MODERATOR và ADMIN được chỉnh sửa game.

Như vậy, requestMatchers sẽ đảm nhiệm việc phân quyền tổng quát theo URL, còn @PreAuthorize và @Secured sẽ đảm nhiệm việc kiểm soát chi tiết ở từng chức năng. Cách kết hợp này giúp hệ thống bảo mật hơn, dễ bảo trì và đáp ứng đầy đủ các yêu cầu nghiệp vụ của Game Arcade.
