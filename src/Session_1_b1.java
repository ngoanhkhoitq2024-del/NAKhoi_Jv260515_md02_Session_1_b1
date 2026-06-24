import java.util.Scanner;

public class Session_1_b1 {
    public static void main(String[] args) {
        // 1. Tạo đối tượng Scanner để nhập dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập bán kính: ");
        double radius = scanner.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.printf("Diện tích: %.2f\n", area);
        scanner.close();
    }
}