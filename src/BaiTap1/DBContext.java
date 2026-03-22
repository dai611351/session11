package BaiTap1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// PHẦN 1 – PHÂN TÍCH
// Vấn đề cốt lõi
//
//Đoạn code của bạn:
//
//return DriverManager.getConnection(...);
//
//→ Mỗi lần gọi là tạo connection mới
//→ Nhưng KHÔNG hề close()

// Vì sao nguy hiểm (đặc biệt hệ thống y tế 24/7)?
//1.  Rò rỉ kết nối (Connection Leak)
//
//Mỗi request → tạo 1 connection
//
//Không đóng → connection bị giữ lại
//
//Sau vài tiếng:
//
//DB hết connection
//
//App không lấy được connection mới → treo
//
// Đây chính là nguyên nhân của lỗi:
//
//Communications link failure
//2.  Cạn kiệt tài nguyên DB
//
//Database (MySQL) có giới hạn:
//
//max_connections (ví dụ: 151)
//
//Nếu vượt:
//
//Request mới → bị từ chối
//
//Hệ thống ngừng hoạt động
//
//3. Giảm hiệu năng nghiêm trọng
//
//Mỗi lần tạo connection = tốn thời gian (TCP + auth)
//
//Không tái sử dụng → cực kỳ chậm
//
//4.  Nguy cơ trong hệ thống y tế
//
//Hệ thống bệnh viện cần:
//
//chạy 24/7
//
//không downtime
//
//Nếu lỗi:
//
//không truy xuất hồ sơ bệnh nhân
//
//ảnh hưởng trực tiếp đến điều trị
//
// Đây là lỗi nghiêm trọng cấp production
//
//5. Thiết kế sai kiến trúc
//
//Không có quản lý tập trung (DBContext)
//
//Không dùng connection pool
//
//Hardcode config
//
// Kết luận phần 1
//
//Sai lầm chính:

//Không đóng connection
//Không quản lý tập trung
//Không tối ưu hiệu năng
public class DBContext {

    // Hằng số cấu hình
    private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
    private static final String USER = "admin";
    private static final String PASSWORD = "med123";

    // Lấy connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}