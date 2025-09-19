package bai5;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        // Tạo đối tượng Scanner để nhập dữ liệu từ người dùng
        Scanner scanner = new Scanner(System.in);

        // Yêu cầu người dùng nhập một số nguyên từ 1 đến 12
        System.out.print("Nhập một số nguyên từ 1 đến 12: ");
        int monthNumber = scanner.nextInt();

        // Sử dụng cấu trúc switch-case để hiện thị tên tháng và số ngày trong tháng
        switch (monthNumber) {
            case 1,3,5,7,8,10,12:
                System.out.println(" Tháng " + monthNumber + ": có 31 ngày");
                break;
            case 4,6,9,11:
                System.out.println(" Tháng " + monthNumber + ": có 30 ngày");
                break;
            case 2:
                System.out.println(" Tháng " + monthNumber + ": có 28 hoặc 29 ngày");
                break;
            default:
                System.out.println("Tháng không hợp lệ.");
                break;
        }

        // Đóng scanner
        scanner.close();

    }
}
