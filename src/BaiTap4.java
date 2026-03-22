//Sau khi nối chuỗi, câu SQL thực tế sẽ là:
//SELECT * FROM Patients WHERE full_name = '' OR '1'='1'
//   Phân tích:
//full_name = '' → thường là false (ít ai có tên rỗng)
//'1'='1' → luôn true
// Toàn bộ điều kiện:
//false OR true → true
//
// Kết quả: mọi dòng trong bảng đều được trả về
//
// Tại sao lại nguy hiểm?
//Hacker không cần biết tên bệnh nhân thật
//Có thể:
//Lấy toàn bộ dữ liệu bệnh nhân
//Thậm chí sửa/xóa dữ liệu nếu query nguy hiểm hơn
//Đây là lỗi nối chuỗi trực tiếp input vào SQL

import java.sql.*;
import java.util.Scanner;

public class BaiTap4 {

    //  Cách viết sai (dễ bị SQL Injection)
    public static void searchPatientVulnerable(Connection conn, String patientName) throws SQLException {
        String sql = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("=== Kết quả (Vulnerable) ===");
        while (rs.next()) {
            System.out.println(rs.getString("full_name"));
        }
    }

    //  Cách viết đúng (an toàn)
    public static void searchPatientSafe(Connection conn, String patientName) throws SQLException {
        String sql = "SELECT * FROM Patients WHERE full_name = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, patientName);

        ResultSet rs = pstmt.executeQuery();

        System.out.println("=== Kết quả (Safe) ===");
        while (rs.next()) {
            System.out.println(rs.getString("full_name"));
        }
    }

    //  Validate input (tùy chọn thêm)
    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z\\s]+");
    }

    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=HospitalDB";
        String user = "sa";
        String password = "123456";

        Scanner scanner = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            System.out.print("Nhập tên bệnh nhân: ");
            String input = scanner.nextLine();

            // Test tấn công SQL Injection:
            // nhập: ' OR '1'='1

            // Gọi hàm lỗi
            searchPatientVulnerable(conn, input);

            System.out.println();

            //  Kiểm tra input trước khi query (optional)
            if (!isValidName(input)) {
                System.out.println("Tên không hợp lệ!");
                return;
            }

            // Gọi hàm an toàn
            searchPatientSafe(conn, input);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
