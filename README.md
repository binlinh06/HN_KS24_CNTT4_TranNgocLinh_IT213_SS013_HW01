# BÀI 1: CẤU HÌNH MULTI-SERVER MCP CLIENT & XỬ LÝ BẪY STDIO POLLUTION TRÊN WINDOWS

## 📌 1. Triệt Tiêu Lỗi Stdio Pollution Trên Windows
- **Vấn đề**: Khi khởi chạy MCP Server dưới dạng tiến trình con (`cmd.exe /c npx ...`), mọi log debug từ Spring Boot hoặc Hibernate in ra `stdout` sẽ phá hỏng khung JSON-RPC.
- **Giải pháp**:
  1. Cấu hình `logback-spring.xml` chuyển toàn bộ log sang `System.err` (Standard Error).
  2. Tắt hoàn toàn Banner hiển thị của Spring Boot bằng `spring.main.banner-mode: "off"`.

---

## 📌 2. Phân Tích Kịch Bản What-if (Subprocess Management)

### a) Khi tiến trình con MCP Server bị crash hoặc treo (Timeout)
- **Rủi ro**: MCP Client sẽ bị phong tỏa luồng I/O (Thread Blocked) chờ đợi vô thời hạn nếu không thiết lập Handshake Timeout.
- **Giải pháp**: Cấu hình Handshake Timeout (mặc định 10 giây). Nếu quá 10 giây tiến trình con không phản hồi khung JSON-RPC `init`, client tự động hủy socket và kích hoạt fallback mode.

### b) Phương án dọn dẹp tiến trình mồ côi (Orphaned Subprocesses) trên Windows
- Khi ứng dụng Spring Boot tắt, các tiến trình `node.exe` hoặc `npx.cmd` có thể bị rò rỉ và tiếp tục chạy ngầm tiêu tốn RAM/CPU.
- **Giải pháp**: Đăng ký Shutdown Hook (`Runtime.getRuntime().addShutdownHook(...)`) kết hợp với lệnh `taskkill /F /PID <pid>` để tiêu diệt triệt để tiến trình con trước khi JVM thoát.
