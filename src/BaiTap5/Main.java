package BaiTap5;

import BaiTap5.model.Doctor;
import BaiTap5.service.DoctorService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorService service = new DoctorService();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê theo chuyên khoa");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1:
                        service.showAll();
                        break;

                    case 2:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Chuyên khoa: ");
                        String specialty = sc.nextLine();

                        // Validate đơn giản
                        if (name.isEmpty() || specialty.isEmpty()) {
                            System.out.println("Dữ liệu không hợp lệ!");
                            break;
                        }

                        service.addDoctor(new Doctor(id, name, specialty));
                        break;

                    case 3:
                        service.statistic();
                        break;

                    case 4:
                        System.out.println("Thoát...");
                        return;

                    default:
                        System.out.println("Chọn sai!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}