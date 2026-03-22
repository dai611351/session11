package BaiTap3;

import BaiTap1.DBContext;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BedRepository {

    public void updateBedStatus(int bedId) {
        String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";

        try (
                Connection conn = DBContext.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {

            // Gán giá trị
            stmt.setString(1, "Occupied");
            stmt.setInt(2, bedId);

            // Thực thi
            int rows = stmt.executeUpdate();

            // Kiểm tra kết quả
            if (rows > 0) {
                System.out.println("Cập nhật giường bệnh thành công!");
            } else {
                System.out.println("❌ Mã giường không tồn tại!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}