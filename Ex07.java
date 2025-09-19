package bai7;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
//        Tạo đối tượng Scanner để nhập dữ liệu từ người dùng
        Scanner scanner = new Scanner(System.in);

//         Nhập ba cạnh của tam giác
        System.out.println("Nhập độ dài ba cạnh của tam giác:");
        System.out.print("Cạnh a: ");
        double a = scanner.nextDouble();
        System.out.print("Cạnh b: ");
        double b = scanner.nextDouble();
        System.out.print("Cạnh c: ");
        double c = scanner.nextDouble();

//         Kiểm tra điều kiện tam giác hợp lệ:
        if ((a + b > c) && (a + c > b) && (b + c > a) ){

            //        Phân loại tam giác
            if (a == b && b == c) {
                System.out.println("Loại tam giác: Tam giác đều.");
            }else if (a == b || a == c || b == c) {
                System.out.println("Loại tam giác: Tam giác cân.");
            }else if ((a * a + b * b == c * c) || (a * a + c * c == b * b) || (b * b + c * c == a * a)) {
                System.out.println("Loại tam giác: Tam giác vuông.");
            }else
                System.out.println("Loại tam giác: Tam giác thường.");
        } else {
            System.out.println("Ba cạnh không tạo thành tam giác.");
        }

        scanner.close();

    }
}
