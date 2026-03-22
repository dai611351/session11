package BaiTap2;

import BaiTap1.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//Vì sao if không đủ?
//
//if (rs.next()) chỉ chạy 1 lần duy nhất
//
//Chỉ kiểm tra và xử lý dòng đầu tiên
//
// Kết quả:
//
//Nếu có nhiều thuốc → chỉ in 1 thuốc đầu tiên
//
//Không đáp ứng yêu cầu: in toàn bộ danh sách
public class PharmacyRepository {

    public void printAllMedicines() {
        String sql = "SELECT medicine_name, stock FROM Pharmacy";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
        ) {

            boolean isEmpty = true;

            while (rs.next()) {
                isEmpty = false;

                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Tên thuốc: " + name + " | Số lượng tồn: " + stock);
            }

            if (isEmpty) {
                System.out.println("Danh mục thuốc trống.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}