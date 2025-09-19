package bai6;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
//        Tạo đối tượng Scanner để nhập dữ liệu từ người dùng
        Scanner scanner = new Scanner(System.in);

// .    Mời người dùng nhập từ bàn phím một số nguyên N (N có thể âm)
        System.out.print("Nhập một số nguyên N: ");
        int n = scanner.nextInt();

//        Nếu số là âm, chuyển nó thành số dương.
        int soDuongN = Math.abs(n);

//        khởi tạo biến tổng
        int tongChuSo = 0;

//        Sử dụng vòng lặp để tách từng chữ số của N (lấy phần dư khi chia 10).
        while (soDuongN > 0) {
            int chuSo = soDuongN % 10; // Lấy chữ số cuối cùng (phần dư khi chia cho 10)
            tongChuSo += chuSo;       // Cộng chữ số đó vào tổng
            soDuongN /= 10;          // Cập nhật lại số, loại bỏ chữ số cuối cùng
        }

//        In ra tổng của các chữ số.
        System.out.println("Tổng các chữ số của " + n + " là: " + tongChuSo);

//        Đóng đối tượng Scanner
        scanner.close();
    }
}
