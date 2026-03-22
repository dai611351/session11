package BaiTap3;
// PHẦN 1 – PHÂN TÍCH
// executeUpdate() trả về gì?
//int rows = stmt.executeUpdate(sql);
//
// Giá trị trả về:
//
//Là số dòng bị ảnh hưởng (affected rows)
//
// Ý nghĩa
//Giá trị	Ý nghĩa
//> 0	Cập nhật thành công
//= 0	 Không có dòng nào bị ảnh hưởng
// Vấn đề trong code đề bài
//stmt.executeUpdate(sql);
//System.out.println("Đã cập nhật giường bệnh thành công!");
//
// Sai ở chỗ:
//
//Không kiểm tra kết quả trả về
//
//Luôn in "thành công"
//
//️ Hậu quả
//
//Khi:
//
//bed_id = 999 (không tồn tại)
//
//SQL chạy không lỗi
//
//Nhưng:
//
//rows = 0
//
// Hệ thống vẫn báo:
//
//"Đã cập nhật thành công"
//
// Gây hiểu nhầm cho y tá
//
// Kết luận
//
// Cần dùng giá trị trả về của executeUpdate() để:
//
//Xác định thành công hay thất bại
//
//Thông báo đúng

public class Main {
    public static void main(String[] args) {
        BedRepository repo = new BedRepository();

        repo.updateBedStatus(1);     // tồn tại
        repo.updateBedStatus(999);   // không tồn tại
    }
}